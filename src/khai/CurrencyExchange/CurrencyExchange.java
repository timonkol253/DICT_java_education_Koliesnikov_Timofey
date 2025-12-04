package khai.CurrencyExchange;

import java.util.Locale;
import java.util.Scanner;

public class CurrencyExchange {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);

        // Курси обміну (1 mycoin = X валюти)
        double arsRate = 0.82;   // Аргентинське песо
        double hnlRate = 0.17;   // Гондураська лемпіра
        double audRate = 1.9622; // Австралійський долар
        double madRate = 0.208;  // Марокканський дирхам

        // Зчитування кількості mycoins
        System.out.print("> ");
        double mycoins = scanner.nextDouble();

        // Конвертація у різні валюти
        double ars = mycoins * arsRate;
        double hnl = mycoins * hnlRate;
        double aud = mycoins * audRate;
        double mad = mycoins * madRate;

        // Виведення результатів (округлення до 2 знаків)
        System.out.printf("I will get %.2f ARS from the sale of %.1f mycoins.%n", ars, mycoins);
        System.out.printf("I will get %.2f HNL from the sale of %.1f mycoins.%n", hnl, mycoins);
        System.out.printf("I will get %.2f AUD from the sale of %.1f mycoins.%n", aud, mycoins);
        System.out.printf("I will get %.2f MAD from the sale of %.1f mycoins.%n", mad, mycoins);

        scanner.close();
    }
}