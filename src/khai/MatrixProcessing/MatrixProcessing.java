package khai.MatrixProcessing;

import java.util.Scanner;

public class MatrixProcessing {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Вхід:");

        // Зчитуємо матрицю A
        int nA = scanner.nextInt();
        int mA = scanner.nextInt();
        int[][] matrixA = new int[nA][mA];
        for (int i = 0; i < nA; i++) {
            for (int j = 0; j < mA; j++) {
                matrixA[i][j] = scanner.nextInt();
            }
        }

        // Зчитуємо матрицю B
        int nB = scanner.nextInt();
        int mB = scanner.nextInt();
        int[][] matrixB = new int[nB][mB];
        for (int i = 0; i < nB; i++) {
            for (int j = 0; j < mB; j++) {
                matrixB[i][j] = scanner.nextInt();
            }
        }

        System.out.println("Вихід:");

        // Перевірка розмірів
        if (nA != nB || mA != mB) {
            System.out.println("ERROR");
        } else {
            for (int i = 0; i < nA; i++) {
                for (int j = 0; j < mA; j++) {
                    if (j > 0) System.out.print(" ");
                    System.out.print(matrixA[i][j] + matrixB[i][j]);
                }
                System.out.println();
            }
        }

        scanner.close();
    }
}