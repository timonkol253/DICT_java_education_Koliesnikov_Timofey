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
                case 5 -> calculateDeterminant();
                case 6 -> inverseMatrix();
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
        System.out.println("5. Calculate a determinant");
        System.out.println("6. Inverse matrix");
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

        double[][] result = null;

        switch (transposeChoice) {
            case 1 -> result = transposeMainDiagonal(matrix, n, m);
            case 2 -> result = transposeSideDiagonal(matrix, n, m);
            case 3 -> result = transposeVertical(matrix, n, m);
            case 4 -> result = transposeHorizontal(matrix, n, m);
            default -> {
                System.out.println("Invalid option.");
                return;
            }
        }

        printResult(result);
    }

    private static double[][] transposeMainDiagonal(double[][] matrix, int n, int m) {
        double[][] transposed = new double[m][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                transposed[j][i] = matrix[i][j];
            }
        }
        return transposed;
    }

    private static double[][] transposeSideDiagonal(double[][] matrix, int n, int m) {
        double[][] transposed = new double[m][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                transposed[m - 1 - j][n - 1 - i] = matrix[i][j];
            }
        }
        return transposed;
    }

    private static double[][] transposeVertical(double[][] matrix, int n, int m) {
        double[][] transposed = new double[n][m];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                transposed[i][m - 1 - j] = matrix[i][j];
            }
        }
        return transposed;
    }

    private static double[][] transposeHorizontal(double[][] matrix, int n, int m) {
        double[][] transposed = new double[n][m];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                transposed[n - 1 - i][j] = matrix[i][j];
            }
        }
        return transposed;
    }

    // Визначник
    private static void calculateDeterminant() {
        System.out.print("Enter matrix size: > ");
        int n = scanner.nextInt();
        int m = scanner.nextInt();

        if (n != m) {
            System.out.println("The operation cannot be performed.");
            return;
        }

        double[][] matrix = readMatrix("Enter matrix:", n, m);
        double det = determinant(matrix, n);

        System.out.println("The result is:");
        if (det == Math.floor(det) && !Double.isInfinite(det)) {
            System.out.println((long) det);
        } else {
            System.out.println(det);
        }
    }

    private static double determinant(double[][] matrix, int size) {
        if (size == 1) return matrix[0][0];
        if (size == 2) return matrix[0][0] * matrix[1][1] - matrix[0][1] * matrix[1][0];

        double det = 0.0;
        for (int j = 0; j < size; j++) {
            double[][] minor = getMinor(matrix, size, 0, j);
            double sign = (j % 2 == 0) ? 1.0 : -1.0;
            det += sign * matrix[0][j] * determinant(minor, size - 1);
        }
        return det;
    }

    private static double[][] getMinor(double[][] matrix, int size, int row, int col) {
        double[][] minor = new double[size - 1][size - 1];
        int mi = 0;
        for (int i = 0; i < size; i++) {
            if (i == row) continue;
            int mj = 0;
            for (int j = 0; j < size; j++) {
                if (j == col) continue;
                minor[mi][mj] = matrix[i][j];
                mj++;
            }
            mi++;
        }
        return minor;
    }

    // Обернена матриця
    private static void inverseMatrix() {
        System.out.print("Enter matrix size: > ");
        int n = scanner.nextInt();
        int m = scanner.nextInt();

        if (n != m) {
            System.out.println("The operation cannot be performed.");
            return;
        }

        double[][] matrix = readMatrix("Enter matrix:", n, m);
        double det = determinant(matrix, n);

        if (Math.abs(det) < 1e-10) {
            System.out.println("This matrix doesn't have an inverse.");
            return;
        }

        // Побудуємо матрицю алгебраїчних доповнень
        double[][] cofactor = new double[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                double[][] minor = getMinor(matrix, n, i, j);
                double minorDet = determinant(minor, n - 1);
                double sign = ((i + j) % 2 == 0) ? 1.0 : -1.0;
                cofactor[i][j] = sign * minorDet;
            }
        }

        // Транспонуємо (союзна матриця)
        double[][] adjugate = transposeMainDiagonal(cofactor, n, n);

        // Поділити на детермінант
        double[][] inverse = new double[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                inverse[i][j] = adjugate[i][j] / det;
            }
        }

        printInverseResult(inverse);
    }

    private static void printInverseResult(double[][] matrix) {
        System.out.println("The result is:");
        for (double[] row : matrix) {
            for (int j = 0; j < row.length; j++) {
                if (j > 0) System.out.print(" ");
                double val = row[j];
                double rounded = Math.round(val * 100.0) / 100.0;

                if (rounded == (long) rounded) {
                    System.out.print((long) rounded);
                } else {
                    String s = String.format("%.2f", rounded);
                    s = s.replaceFirst("\\.?0*$", ""); // Видаляє зайві нулі
                    System.out.print(s);
                }
            }
            System.out.println();
        }
    }

    // Допоміжні методи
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