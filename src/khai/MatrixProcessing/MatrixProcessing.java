package khai.MatrixProcessing;

import java.util.Scanner;

public class MatrixProcessing {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Вхід:");

        // Зчитуємо розміри матриці
        int n = scanner.nextInt();
        int m = scanner.nextInt();

        // Зчитуємо матрицю
        int[][] matrix = new int[n][m];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                matrix[i][j] = scanner.nextInt();
            }
        }

        // Зчитуємо константу (останній рядок)
        int constant = scanner.nextInt();

        System.out.println("Вихід:");

        // Множимо кожен елемент на константу і виводимо
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (j > 0) System.out.print(" ");
                System.out.print(matrix[i][j] * constant);
            }
            System.out.println();
        }

        scanner.close();
    }
}