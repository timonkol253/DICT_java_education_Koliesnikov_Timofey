package khai.WebPageScraper;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
 * Клас для вилучення інформації про фільми зі сторінок IMDb.
 */
public class WebPageScraper {

    /**
     * Основний метод програми.
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Input the URL: > ");
        String url = scanner.nextLine().trim();

        scrapeMoviePage(url);

        scanner.close();
    }

    /**
     * Вилучає інформацію про фільм зі сторінки IMDb.
     * Витягує назву та опис фільму з наданої URL-адреси.
     * URL-адреса повинна містити слово 'title', щоб розглядатися як дійсна сторінка фільму IMDb.
     *
     * @param url URL-адреса IMDb для аналізу
     */
    private static void scrapeMoviePage(String url) {
        // Перевіряємо, чи містить URL слово 'title'
        if (!url.contains("title")) {
            System.out.println("Invalid movie page!");
            return;
        }

        try {
            // Створюємо з'єднання та встановлюємо заголовок Accept-Language для отримання вмісту англійською мовою
            org.jsoup.Connection connection = Jsoup.connect(url);
            connection.header("Accept-Language", "en-US,en;q=0.5");

            Document doc = connection.get();

            // Вилучаємо назву фільму з тега <title>
            String title = doc.title();

            // Вилучаємо опис фільму з мета-тега
            Element metaDescription = doc.select("meta[name=description]").first();
            String description = "";

            if (metaDescription != null) {
                description = metaDescription.attr("content");
            }

            // Перевіряємо, що були отримані як назва, так і опис
            if (title == null || title.isEmpty() || description.isEmpty()) {
                System.out.println("Invalid movie page!");
                return;
            }

            // Створюємо словник для збереження інформації про фільм
            Map<String, String> movieInfo = new HashMap<>();
            movieInfo.put("title", title);
            movieInfo.put("description", description);

            // Виводимо інформацію про фільм
            System.out.println(title + ": " + description);

        } catch (IOException e) {
            System.out.println("Invalid movie page!");
        }
    }
}