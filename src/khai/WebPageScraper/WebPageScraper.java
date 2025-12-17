package khai.WebPageScraper;

import org.jsoup.Jsoup;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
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

        savePageContent(url);

        scanner.close();
    }

    /**
     * Зберігає вихідний код веб-сторінки у файл source.html.
     * Перевіряє статус-код відповіді та зберігає контент у бінарному режимі.
     *
     * @param url URL-адреса сторінки для збереження
     */
    private static void savePageContent(String url) {
        try {
            // Отримуємо відповідь та перевіряємо статус-код
            org.jsoup.Connection.Response response = Jsoup.connect(url)
                    .followRedirects(true)
                    .execute();
            int statusCode = response.statusCode();

            // Перевіряємо, чи код успішний
            if (statusCode != 200) {
                System.out.println("The URL returned " + statusCode + "!");
                return;
            }

            // Отримуємо HTML-контент
            String pageContent = response.body();

            // Зберігаємо контент у файл у бінарному режимі
            Files.write(Paths.get("source.html"), pageContent.getBytes());

            System.out.println("Content saved.");

        } catch (IOException e) {
            System.out.println("The URL returned 404!");
        } catch (Exception e) {
            System.out.println("The URL returned 404!");
        }
    }
}