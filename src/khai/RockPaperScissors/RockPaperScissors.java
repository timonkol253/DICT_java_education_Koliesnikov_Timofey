package khai.RockPaperScissors;

import java.util.Scanner;
import java.util.Random;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;

public class RockPaperScissors {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        // Введення імені користувача
        System.out.print("Enter your name: ");
        String userName = scanner.nextLine().trim();
        System.out.println("Hello, " + userName);

        // Зчитування рейтингу з файлу
        int userRating = readRatingFromFile(userName);

        // Введення списку опцій
        String optionsInput = scanner.nextLine().trim();
        List<String> gameOptions = parseOptions(optionsInput);

        System.out.println("Okay, let's start");

        // Головний цикл гри
        while (true) {
            // Зчитування вводу користувача
            String userInput = scanner.nextLine().trim().toLowerCase();

            // Перевірка команди виходу
            if (userInput.equals("!exit")) {
                System.out.println("Bye!");
                break;
            }

            // Перевірка команди рейтингу
            if (userInput.equals("!rating")) {
                System.out.println("Your rating: " + userRating);
                continue;
            }

            // Перевірка валідності введення
            if (!isValidOption(userInput, gameOptions)) {
                System.out.println("Invalid input");
                continue;
            }

            // Випадковий вибір комп'ютера
            String computerChoice = getRandomOption(random, gameOptions);

            // Визначення результату гри
            int gameResult = getGameResult(userInput, computerChoice, gameOptions);

            // Оновлення рейтингу
            if (gameResult == 1) { // Перемога
                userRating += 100;
            } else if (gameResult == 0) { // Нічия
                userRating += 50;
            }

            // Виведення результату
            String resultMessage = getResultMessage(gameResult, computerChoice);
            System.out.println(resultMessage);
        }

        scanner.close();
    }

    // Парсить список опцій з введення або повертає варіанти за замовчуванням
    private static List<String> parseOptions(String input) {
        List<String> options = new ArrayList<>();

        if (input.isEmpty()) {
            // Варіанти за замовчуванням
            options.add("rock");
            options.add("paper");
            options.add("scissors");
        } else {
            // Парсинг користувацьких опцій
            String[] parts = input.split(",");
            for (String part : parts) {
                options.add(part.trim().toLowerCase());
            }
        }

        return options;
    }

    // Зчитує рейтинг користувача з файлу rating.txt
    private static int readRatingFromFile(String userName) {
        try {
            File file = new File("rating.txt");
            Scanner fileScanner = new Scanner(file);

            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                String[] parts = line.split(" ");

                if (parts.length == 2 && parts[0].equals(userName)) {
                    fileScanner.close();
                    return Integer.parseInt(parts[1]);
                }
            }

            fileScanner.close();
        } catch (FileNotFoundException e) {
            // Файл не знайдено, повертаємо 0
        }

        return 0;
    }

    // Перевіряє, чи є введення валідним варіантом
    private static boolean isValidOption(String input, List<String> options) {
        return options.contains(input);
    }

    // Повертає випадковий варіант зі списку опцій
    private static String getRandomOption(Random random, List<String> options) {
        int randomIndex = random.nextInt(options.size());
        return options.get(randomIndex);
    }

    // Визначає результат гри: -1 (програш), 0 (нічия), 1 (перемога)
    private static int getGameResult(String userChoice, String computerChoice, List<String> options) {
        // Перевірка на нічию
        if (userChoice.equals(computerChoice)) {
            return 0;
        }

        // Перевірка на перемогу користувача
        if (isUserWinner(userChoice, computerChoice, options)) {
            return 1;
        }

        // Програш користувача
        return -1;
    }

    // Перевіряє, чи виграв користувач за правилами циклічної гри
    private static boolean isUserWinner(String userChoice, String computerChoice, List<String> options) {
        int userIndex = options.indexOf(userChoice);
        int computerIndex = options.indexOf(computerChoice);

        // Створюємо список опцій, які програють userChoice
        List<String> beatenOptions = new ArrayList<>();
        int totalOptions = options.size();
        int halfSize = totalOptions / 2;

        // Беремо наступні halfSize опцій після userChoice (циклічно)
        for (int i = 1; i <= halfSize; i++) {
            int index = (userIndex + i) % totalOptions;
            beatenOptions.add(options.get(index));
        }

        // Перевіряємо, чи computerChoice в списку опцій, які програють userChoice
        return beatenOptions.contains(computerChoice);
    }

    // Повертає текст повідомлення залежно від результату гри
    private static String getResultMessage(int gameResult, String computerChoice) {
        if (gameResult == 0) {
            return "There is a draw (" + computerChoice + ")";
        } else if (gameResult == 1) {
            return "Well done. The computer chose " + computerChoice + " and failed";
        } else {
            return "Sorry, but the computer chose " + computerChoice;
        }
    }
}