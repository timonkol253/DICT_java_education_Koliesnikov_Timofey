package khai.CurrencyExchange;

import org.json.JSONObject;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;

public class CurrencyExchange {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);

        // Кеш для зберігання курсів валют
        Map<String, Double> cache = new HashMap<>();

        try {
            // Запитуємо базову валюту (вона залишається незмінною)
            System.out.print("> ");
            String baseCurrency = scanner.nextLine().toUpperCase().trim();

            // Перевірка на порожнє введення
            if (baseCurrency.isEmpty()) {
                return;
            }

            // Завантажуємо дані з FloatRates для базової валюти
            String url = "http://www.floatrates.com/daily/" + baseCurrency.toLowerCase() + ".json";

            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .build();

            HttpResponse<String> response = client.send(request,
                    HttpResponse.BodyHandlers.ofString());

            JSONObject jsonResponse = new JSONObject(response.body());

            // Зберігаємо курси USD та EUR у кеш
            if (jsonResponse.has("usd")) {
                JSONObject usdData = jsonResponse.getJSONObject("usd");
                cache.put("USD", usdData.getDouble("rate"));
            }

            if (jsonResponse.has("eur")) {
                JSONObject eurData = jsonResponse.getJSONObject("eur");
                cache.put("EUR", eurData.getDouble("rate"));
            }

            // Цикл для багаторазової конвертації
            while (true) {
                // Запитуємо цільову валюту
                System.out.print("> ");
                String targetCurrency = scanner.nextLine().toUpperCase().trim();

                // Якщо введення порожнє - виходимо
                if (targetCurrency.isEmpty()) {
                    break;
                }

                // Запитуємо суму
                System.out.print("> ");
                if (!scanner.hasNextDouble()) {
                    break;
                }
                double amount = scanner.nextDouble();
                scanner.nextLine(); // Очищуємо буфер

                // Перевіряємо кеш
                System.out.println("Checking the cache...");

                double exchangeRate;

                // Якщо валюта в кеші
                if (cache.containsKey(targetCurrency)) {
                    System.out.println("It is in the cache!");
                    exchangeRate = cache.get(targetCurrency);
                } else {
                    // Якщо валюти немає в кеші - робимо запит
                    System.out.println("Sorry, but it is not in the cache!");

                    String targetCurrencyLower = targetCurrency.toLowerCase();

                    if (jsonResponse.has(targetCurrencyLower)) {
                        JSONObject targetData = jsonResponse.getJSONObject(targetCurrencyLower);
                        exchangeRate = targetData.getDouble("rate");

                        // Зберігаємо в кеші
                        cache.put(targetCurrency, exchangeRate);
                    } else {
                        System.out.println("Error: Currency " + targetCurrency + " not found");
                        continue;
                    }
                }

                // Виконуємо розрахунок та виводимо результат
                double result = amount * exchangeRate;
                System.out.printf("You received %.2f %s.%n", result, targetCurrency);
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            scanner.close();
        }
    }
}