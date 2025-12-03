package khai.RockPaperScissors;

import java.util.Scanner;

public class RockPaperScissors {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Зчитування вводу користувача
        String userChoice = scanner.nextLine().trim().toLowerCase();

        // Визначення варіанту, який перемагає вибір користувача
        String computerChoice = getWinningOption(userChoice);

        // Виведення результату
        System.out.println("Sorry, but the computer chose " + computerChoice);

        scanner.close();
    }

    // Повертає варіант, який перемагає вибір користувача
    private static String getWinningOption(String userChoice) {
        switch (userChoice) {
            case "rock":
                return "paper";
            case "paper":
                return "scissors";
            case "scissors":
                return "rock";
            default:
                return "unknown";
        }
    }
}
