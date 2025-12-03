package khai.RockPaperScissors;

import java.util.Scanner;
import java.util.Random;

public class RockPaperScissors {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        // Головний цикл гри
        while (true) {
            // Зчитування вводу користувача
            String userInput = scanner.nextLine().trim().toLowerCase();

            // Перевірка команди виходу
            if (userInput.equals("!exit")) {
                System.out.println("Bye!");
                break;
            }

            // Перевірка валідності введення
            if (!isValidOption(userInput)) {
                System.out.println("Invalid input");
                continue;
            }

            // Випадковий вибір комп'ютера
            String computerChoice = getRandomOption(random);

            // Визначення результату гри
            String result = determineWinner(userInput, computerChoice);

            // Виведення результату
            System.out.println(result);
        }

        scanner.close();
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

    // Визначає переможця та повертає відповідне повідомлення
    private static String determineWinner(String userChoice, String computerChoice) {
        // Перевірка на нічию
        if (userChoice.equals(computerChoice)) {
            return "There is a draw (" + computerChoice + ")";
        }

        // Перевірка на перемогу користувача
        if (isUserWinner(userChoice, computerChoice)) {
            return "Well done. The computer chose " + computerChoice + " and failed";
        }

        // Програш користувача
        return "Sorry, but the computer chose " + computerChoice;
    }

    // Перевіряє, чи виграв користувач
    private static boolean isUserWinner(String userChoice, String computerChoice) {
        return (userChoice.equals("rock") && computerChoice.equals("scissors")) ||
                (userChoice.equals("paper") && computerChoice.equals("rock")) ||
                (userChoice.equals("scissors") && computerChoice.equals("paper"));
    }
}