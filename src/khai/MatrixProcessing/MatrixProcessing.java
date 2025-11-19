package khai.MatrixProcessing;

import java.util.Scanner;

public class MatrixProcessing {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            printMenu();
            int choice = scanner.nextInt();

            switch (choice) {
                case 1 -> addMatrices();
                case 2 -> multiplyByConstant();
                case 3 -> multiplyMatrices();
                case 4 -> transposeMatrix();
                case 0 -> {
                    System.out.println("Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid option. Try again.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("1. Add matrices");
        System.out.println("2. Multiply matrix by a constant");
        System.out.println("3. Multiply matrices");
        System.out.println("4. Transpose matrix");
        System.out.println("0. Exit");
        System.out.print("Your choice: > ");
    }

    // Додавання матриць
    private static void addMatrices() {
        System.out.print("Enter size of first matrix: > ");
        int n1 = scanner.nextInt();
        int m1 = scanner.nextInt();
        double[][] A = readMatrix("Enter first matrix:", n1, m1);

        System.out.print("Enter size of second matrix: > ");
        int n2 = scanner.nextInt();
        int m2 = scanner.nextInt();
        double[][] B = readMatrix("Enter second matrix:", n2, m2);

        if (n1 != n2 || m1 != m2) {
            System.out.println("The operation cannot be performed.");
            return;
        }

        double[][] C = new double[n1][m1];
        for (int i = 0; i < n1; i++) {
            for (int j = 0; j < m1; j++) {
                C[i][j] = A[i][j] + B[i][j];
            }
        }

        printResult(C);
    }

    // Множення на константу
    private static void multiplyByConstant() {
        System.out.print("Enter size of matrix: > ");
        int n = scanner.nextInt();
        int m = scanner.nextInt();
        double[][] matrix = readMatrix("Enter matrix:", n, m);

        System.out.print("Enter constant: > ");
        double constant = scanner.nextDouble();

        double[][] result = new double[n][m];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                result[i][j] = matrix[i][j] * constant;
            }
        }

        printResult(result);
    }

    // Множення матриць
    private static void multiplyMatrices() {
        System.out.print("Enter size of first matrix: > ");
        int n1 = scanner.nextInt();
        int m1 = scanner.nextInt();
        double[][] A = readMatrix("Enter first matrix:", n1, m1);

        System.out.print("Enter size of second matrix: > ");
        int n2 = scanner.nextInt();
        int m2 = scanner.nextInt();
        double[][] B = readMatrix("Enter second matrix:", n2, m2);

        if (m1 != n2) {
            System.out.println("The operation cannot be performed.");
            return;
        }

        double[][] C = new double[n1][m2];
        for (int i = 0; i < n1; i++) {
            for (int j = 0; j < m2; j++) {
                for (int k = 0; k < m1; k++) {
                    C[i][j] += A[i][k] * B[k][j];
                }
            }
        }

        printResult(C);
    }

    // Транспонування матриці
    private static void transposeMatrix() {
        System.out.println("1. Main diagonal");
        System.out.println("2. Side diagonal");
        System.out.println("3. Vertical line");
        System.out.println("4. Horizontal line");
        System.out.print("Your choice: > ");
        int transposeChoice = scanner.nextInt();

        System.out.print("Enter matrix size: > ");
        int n = scanner.nextInt();
        int m = scanner.nextInt();
        double[][] matrix = readMatrix("Enter matrix:", n, m);

        double[][] result = switch (transposeChoice) {
            case 1 -> transposeMainDiagonal(matrix, n, m);
            case 2 -> transposeSideDiagonal(matrix, n, m);
            case 3 -> transposeVertical(matrix, n, m);
            case 4 -> transposeHorizontal(matrix, n, m);
            default -> {
                System.out.println("Invalid option.");
                yield null;
            }
        };

        if (result != null) {
            printResult(result);
        }
    }

    // 1. Main diagonal: A[i][j] → A[j][i]
    private static double[][] transposeMainDiagonal(double[][] matrix, int n, int m) {
        double[][] transposed = new double[m][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                transposed[j][i] = matrix[i][j];
            }
        }
        return transposed;
    }

    // 2. Side diagonal: A[i][j] → A'[m-1-j][n-1-i]
    private static double[][] transposeSideDiagonal(double[][] matrix, int n, int m) {
        double[][] transposed = new double[m][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                transposed[m - 1 - j][n - 1 - i] = matrix[i][j];
            }
        }
        return transposed;
    }

    // 3. Vertical line: A[i][j] → A[i][m-1-j]
    private static double[][] transposeVertical(double[][] matrix, int n, int m) {
        double[][] transposed = new double[n][m];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                transposed[i][m - 1 - j] = matrix[i][j];
            }
        }
        return transposed;
    }

    // 4. Horizontal line: A[i][j] → A[n-1-i][j]
    private static double[][] transposeHorizontal(double[][] matrix, int n, int m) {
        double[][] transposed = new double[n][m];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                transposed[n - 1 - i][j] = matrix[i][j];
            }
        }
        return transposed;
    }

    //Допоміжні методи
    private static double[][] readMatrix(String prompt, int rows, int cols) {
        System.out.println(prompt);
        double[][] matrix = new double[rows][cols];
        for (int i = 0; i < rows; i++) {
            System.out.print("> ");
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = scanner.nextDouble();
            }
        }
        return matrix;
    }

    private static void printResult(double[][] matrix) {
        System.out.println("The result is:");
        for (double[] row : matrix) {
            for (int j = 0; j < row.length; j++) {
                if (j > 0) {
                    System.out.print(" ");
                }
                double val = row[j];
                // Виводимо ціле число без .0, інакше — як double
                if (val == Math.floor(val) && !Double.isInfinite(val)) {
                    System.out.print((long) val);
                } else {
                    System.out.print(val);
                }
            }
            System.out.println();
        }
    }
}