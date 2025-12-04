package khai.CurrencyExchange;

import org.json.JSONObject;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Locale;
import java.util.Scanner;

public class CurrencyExchange {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);

        try {
            // Запитуємо базову валюту (з якої конвертуємо)
            System.out.print("> ");
            String baseCurrency = scanner.nextLine().toUpperCase().trim();

            // Запитуємо цільову валюту (в яку конвертуємо)
            System.out.print("> ");
            String targetCurrency = scanner.nextLine().toUpperCase().trim();

            // Запитуємо суму
            System.out.print("> ");
            double amount = scanner.nextDouble();

            // Формуємо URL для запиту (завантажуємо курси для базової валюти)
            String url = "http://www.floatrates.com/daily/" + baseCurrency.toLowerCase() + ".json";

            // Створюємо HTTP клієнт та запит
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .build();

            // Відправляємо запит і отримуємо відповідь
            HttpResponse<String> response = client.send(request,
                    HttpResponse.BodyHandlers.ofString());

            // Парсимо JSON відповідь
            JSONObject jsonResponse = new JSONObject(response.body());

            // Отримуємо курс для цільової валюти
            String targetCurrencyLower = targetCurrency.toLowerCase();

            if (!jsonResponse.has(targetCurrencyLower)) {
                System.out.println("Error: Currency " + targetCurrency + " not found");
                return;
            }

            JSONObject targetData = jsonResponse.getJSONObject(targetCurrencyLower);
            double exchangeRate = targetData.getDouble("rate");

            // Конвертуємо суму
            double result = amount * exchangeRate;

            // Виводимо результат
            System.out.println(result);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            scanner.close();
        }
    }
}