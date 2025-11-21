package khai.CreditCalculator;

import java.util.Scanner;
import java.lang.Math;

public class CreditCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(java.util.Locale.US);

        System.out.println("What do you want to calculate?");
        System.out.println("type \"n\" for number of monthly payments,");
        System.out.println("type \"a\" for annuity monthly payment amount,");
        System.out.println("type \"p\" for loan principal:");
        String choice = scanner.next();

        if (choice.equals("n")) {
            // Розрахунок кількості місяців
            System.out.println("Enter the loan principal:");
            double principal = scanner.nextDouble();

            System.out.println("Enter the monthly payment:");
            double monthlyPayment = scanner.nextDouble();

            System.out.println("Enter the loan interest:");
            double annualInterest = scanner.nextDouble();
            double monthlyRate = annualInterest / 12 / 100; // місячна ставка

            // n = log(A / (A - i*P)) / log(1 + i)
            double numerator = Math.log(monthlyPayment / (monthlyPayment - monthlyRate * principal));
            double denominator = Math.log(1 + monthlyRate);
            double monthsDouble = numerator / denominator;

            int months = (int) Math.ceil(monthsDouble); // округлення вгору

            int years = months / 12;
            int remainingMonths = months % 12;

            if (years == 0) {
                System.out.println("It will take " + remainingMonths + " month" + (remainingMonths != 1 ? "s" : "") + " to repay this loan!");
            } else if (remainingMonths == 0) {
                System.out.println("It will take " + years + " year" + (years != 1 ? "s" : "") + " to repay this loan!");
            } else {
                System.out.println("It will take " + years + " year" + (years != 1 ? "s" : "") + " and " + remainingMonths + " month" + (remainingMonths != 1 ? "s" : "") + " to repay this loan!");
            }

        } else if (choice.equals("a")) {
            // Розрахунок аннуїтетного платежу
            System.out.println("Enter the loan principal:");
            double principal = scanner.nextDouble();

            System.out.println("Enter the number of periods:");
            int periods = scanner.nextInt();

            System.out.println("Enter the loan interest:");
            double annualInterest = scanner.nextDouble();
            double monthlyRate = annualInterest / 12 / 100;

            // A = P * i * (1+i)^n / ((1+i)^n - 1)
            double power = Math.pow(1 + monthlyRate, periods);
            double annuity = principal * monthlyRate * power / (power - 1);

            int monthlyPayment = (int) Math.ceil(annuity); // округлення вгору

            System.out.println("Your monthly payment = " + monthlyPayment + "!");

        } else if (choice.equals("p")) {
            // Розрахунок основної суми кредиту
            System.out.println("Enter the annuity payment:");
            double annuity = scanner.nextDouble();

            System.out.println("Enter the number of periods:");
            int periods = scanner.nextInt();

            System.out.println("Enter the loan interest:");
            double annualInterest = scanner.nextDouble();
            double monthlyRate = annualInterest / 12 / 100;

            // P = A * [(1+i)^n - 1] / [i * (1+i)^n]
            double power = Math.pow(1 + monthlyRate, periods);
            double principal = annuity * (power - 1) / (monthlyRate * power);

            int loanPrincipal = (int) Math.round(principal); // округлення до найближчого цілого

            System.out.println("Your loan principal = " + loanPrincipal + "!");
        }

        scanner.close();
    }
}