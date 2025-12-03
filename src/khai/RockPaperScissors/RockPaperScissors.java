package khai.RockPaperScissors;

import java.util.Scanner;
import java.util.Random;
import java.io.File;
import java.io.FileNotFoundException;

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
            if (!isValidOption(userInput)) {
                System.out.println("Invalid input");
                continue;
            }

            // Випадковий вибір комп'ютера
            String computerChoice = getRandomOption(random);

            // Визначення результату гри
            int gameResult = getGameResult(userInput, computerChoice);

            // Оновлення рейтингу
            if (gameResult == 1) { // Перемога
                userRating += 100;
            } else if (gameResult == 0) { // Нічия
                userRating += 50;
            }
            // При програші рейтинг не змінюється

            // Виведення результату
            String resultMessage = getResultMessage(gameResult, computerChoice);
            System.out.println(resultMessage);
        }

        scanner.close();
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

        return 0; // Якщо ім'я не знайдено або файл не існує
    }

    // Перевіряє, чи є введення валідним варіантом
    private static boolean isValidOption(String input) {
        return input.equals("rock") || input.equals("paper") || input.equals("scissors");
    }

    // Повертає випадковий варіант: rock, paper або scissors
    private static String getRandomOption(Random random) {
        String[] options = {"rock", "paper", "scissors"};
        int randomIndex = random.nextInt(options.length);
        return options[randomIndex];
    }

    // Визначає результат гри: -1 (програш), 0 (нічия), 1 (перемога)
    private static int getGameResult(String userChoice, String computerChoice) {
        // Перевірка на нічию
        if (userChoice.equals(computerChoice)) {
            return 0;
        }

        // Перевірка на перемогу користувача
        if (isUserWinner(userChoice, computerChoice)) {
            return 1;
        }

        // Програш користувача
        return -1;
    }

    // Перевіряє, чи виграв користувач
    private static boolean isUserWinner(String userChoice, String computerChoice) {
        return (userChoice.equals("rock") && computerChoice.equals("scissors")) ||
                (userChoice.equals("paper") && computerChoice.equals("rock")) ||
                (userChoice.equals("scissors") && computerChoice.equals("paper"));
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