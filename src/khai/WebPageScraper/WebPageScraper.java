package khai.WebPageScraper;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import java.io.IOException;
import java.io.FileOutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class WebPageScraper {

    private static final String IMDB_DOMAIN = "imdb.com";
    private static final String TITLE_KEYWORD = "title";
    private static final String OUTPUT_FILE = "source.html";
    private static final String NATURE_DOMAIN = "nature.com";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Input the URL: > ");
        String url = scanner.nextLine().trim();

        if (isValidImdbUrl(url)) {
            Map<String, String> result = scrapeMovieData(url);
            if (result != null) {
                System.out.println(result.get("title") + ": " + result.get("description"));
            } else {
                System.out.println("Invalid movie page!");
            }
        } else if (url.toLowerCase().contains(NATURE_DOMAIN)) {
            System.out.print("> ");
            int pages = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("> ");
            String articleType = scanner.nextLine().trim();

            scrapeMultiplePages(pages, articleType);
        } else {
            saveWebPage(url);
        }

        scanner.close();
    }

    public static void scrapeMultiplePages(int numPages, String articleType) {
        for (int pageNum = 1; pageNum <= numPages; pageNum++) {
            String url = "https://www.nature.com/nature/articles?sort=PubDate&year=2023&page=" + pageNum;
            String pageDir = "Page_" + pageNum;

            createDirectory(pageDir);
            scrapePageArticles(url, pageDir, articleType);
        }

        System.out.println("Saved all articles");
    }

    private static void createDirectory(String dirName) {
        try {
            Path path = Paths.get(dirName);
            if (!Files.exists(path)) {
                Files.createDirectory(path);
            }
        } catch (IOException e) {
            System.err.println("Error creating directory: " + e.getMessage());
        }
    }

    private static void scrapePageArticles(String url, String pageDir, String articleType) {
        try {
            Document doc = Jsoup.connect(url)
                    .header("Accept-Language", "en-US,en;q=0.5")
                    .userAgent("Mozilla/5.0")
                    .get();

            Elements articles = doc.select("article");

            for (Element article : articles) {
                Element typeSpan = article.select("span[data-test=article.type]").first();
                if (typeSpan == null) continue;

                String currentType = typeSpan.text().trim();
                if (!currentType.equals(articleType)) continue;

                Element linkElement = article.select("a").first();
                if (linkElement == null) continue;

                String articleUrl = linkElement.attr("href");
                String articleTitle = linkElement.text().trim();

                if (articleTitle.isEmpty() || articleUrl.isEmpty()) continue;

                if (!articleUrl.startsWith("http")) {
                    articleUrl = "https://www.nature.com" + articleUrl;
                }

                try {
                    Document articleDoc = Jsoup.connect(articleUrl)
                            .header("Accept-Language", "en-US,en;q=0.5")
                            .userAgent("Mozilla/5.0")
                            .get();

                    String articleContent = extractArticleContent(articleDoc);
                    if (articleContent == null || articleContent.isEmpty()) continue;

                    String filename = sanitizeFilename(articleTitle);
                    String filepath = pageDir + "/" + filename;

                    saveArticleToFile(articleContent, filepath);
                } catch (IOException e) {
                    continue;
                }
            }

        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    private static String extractArticleContent(Document doc) {
        Element bodyDiv = doc.selectFirst("div[class*=body]");
        if (bodyDiv != null) {
            return bodyDiv.text();
        }

        Elements paragraphs = doc.select("p");
        if (!paragraphs.isEmpty()) {
            StringBuilder content = new StringBuilder();
            for (Element p : paragraphs) {
                content.append(p.text()).append(" ");
            }
            return content.toString();
        }

        return null;
    }

    public static List<String> scrapeNatureArticles(String url) {
        List<String> savedArticles = new ArrayList<>();

        try {
            Document doc = Jsoup.connect(url)
                    .header("Accept-Language", "en-US,en;q=0.5")
                    .userAgent("Mozilla/5.0")
                    .get();

            Elements articles = doc.select("article");

            for (Element article : articles) {
                Element typeSpan = article.select("span[data-test=article.type]").first();
                if (typeSpan == null) continue;

                String articleType = typeSpan.text().trim();
                if (!articleType.equals("News")) continue;

                Element linkElement = article.select("a").first();
                if (linkElement == null) continue;

                String articleUrl = linkElement.attr("href");
                String articleTitle = linkElement.text().trim();

                if (articleTitle.isEmpty() || articleUrl.isEmpty()) continue;

                if (!articleUrl.startsWith("http")) {
                    articleUrl = "https://www.nature.com" + articleUrl;
                }

                try {
                    Document articleDoc = Jsoup.connect(articleUrl)
                            .header("Accept-Language", "en-US,en;q=0.5")
                            .userAgent("Mozilla/5.0")
                            .get();

                    Element bodyDiv = articleDoc.selectFirst("div[class*=body]");
                    if (bodyDiv == null) continue;

                    String articleContent = bodyDiv.text();
                    String filename = sanitizeFilename(articleTitle);

                    if (saveArticleToFile(articleContent, filename)) {
                        savedArticles.add(filename);
                    }
                } catch (IOException e) {
                    continue;
                }
            }

        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }

        return savedArticles;
    }

    private static String sanitizeFilename(String title) {
        String cleaned = title.replaceAll("['\",;:!?—–-]", "");
        cleaned = cleaned.replaceAll("\\s+", "_");
        return cleaned + ".txt";
    }

    private static boolean saveArticleToFile(String content, String filename) {
        try (FileOutputStream fos = new FileOutputStream(filename)) {
            byte[] bytes = content.getBytes(StandardCharsets.UTF_8);
            fos.write(bytes);
            fos.flush();
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    public static void saveWebPage(String url) {
        try {
            org.jsoup.Connection.Response response = Jsoup.connect(url)
                    .header("Accept-Language", "en-US,en;q=0.5")
                    .userAgent("Mozilla/5.0")
                    .execute();

            int statusCode = response.statusCode();

            if (statusCode != 200) {
                System.out.println("The URL returned " + statusCode + "!");
                return;
            }

            String pageContent = response.body();
            saveToFile(pageContent, OUTPUT_FILE);
            System.out.println("Content saved.");

        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    private static void saveToFile(String content, String filename) {
        try (FileOutputStream fos = new FileOutputStream(filename)) {
            byte[] bytes = content.getBytes(StandardCharsets.UTF_8);
            fos.write(bytes);
            fos.flush();
        } catch (IOException e) {
            System.err.println("Error saving file: " + e.getMessage());
        }
    }

    public static Map<String, String> scrapeMovieData(String url) {
        try {
            Document doc = Jsoup.connect(url)
                    .header("Accept-Language", "en-US,en;q=0.5")
                    .userAgent("Mozilla/5.0")
                    .get();

            String title = extractTitle(doc);
            String description = extractDescription(doc);

            if (title != null && !title.isEmpty() &&
                    description != null && !description.isEmpty()) {

                Map<String, String> result = new HashMap<>();
                result.put("title", title);
                result.put("description", description);
                return result;
            }

        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }

        return null;
    }

    private static boolean isValidImdbUrl(String url) {
        return url != null &&
                url.toLowerCase().contains(IMDB_DOMAIN) &&
                url.toLowerCase().contains(TITLE_KEYWORD);
    }

    private static String extractTitle(Document doc) {
        String fullTitle = doc.title();

        if (fullTitle == null || fullTitle.isEmpty()) {
            return null;
        }

        if (fullTitle.contains(" - IMDb")) {
            return fullTitle.replace(" - IMDb", "").trim();
        }

        return fullTitle;
    }

    private static String extractDescription(Document doc) {
        Element metaDescription = doc.select("meta[name=description]").first();

        if (metaDescription != null) {
            String description = metaDescription.attr("content");
            return description.isEmpty() ? null : description;
        }

        return null;
    }
}