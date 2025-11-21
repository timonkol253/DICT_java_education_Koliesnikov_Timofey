package khai.CreditCalculator;

import java.util.Locale;

public class CreditCalculator {
    public static void main(String[] args) {
        // Встановлюємо локаль для коректного парсингу чисел
        Locale.setDefault(Locale.US);

        // Отримуємо параметри
        String type = System.getProperty("type");
        String principalStr = System.getProperty("principal");
        String periodsStr = System.getProperty("periods");
        String interestStr = System.getProperty("interest");
        String paymentStr = System.getProperty("payment");

        // Перевірка наявності типу
        if (type == null || (!type.equals("annuity") && !type.equals("diff"))) {
            System.out.println("Incorrect parameters1");
            return;
        }

        // Перевірка для diff: не може бути payment
        if ("diff".equals(type) && paymentStr != null) {
            System.out.println("Incorrect parameters2");
            return;
        }

        // Перевірка наявності interest
        if (interestStr == null) {
            System.out.println("Incorrect parameters3");
            return;
        }

        // Спробуємо перетворити параметри на числа
        double principal = 0, periods = 0, interest = 0, payment = 0;
        boolean hasPrincipal = false, hasPeriods = false, hasPayment = false;

        try {
            if (principalStr != null) {
                principal = Double.parseDouble(principalStr);
                hasPrincipal = true;
            }
            if (periodsStr != null) {
                periods = Double.parseDouble(periodsStr);
                hasPeriods = true;
            }
            if (paymentStr != null) {
                payment = Double.parseDouble(paymentStr);
                hasPayment = true;
            }
            interest = Double.parseDouble(interestStr);
        } catch (NumberFormatException e) {
            System.out.println("Incorrect parameters");
            return;
        }

        // Перевірка на від'ємні значення
        if ((hasPrincipal && principal <= 0) ||
                (hasPeriods && periods <= 0) ||
                (hasPayment && payment <= 0) ||
                interest < 0) {
            System.out.println("Incorrect parameters");
            return;
        }

        // Підрахунок кількості заданих параметрів (без payment для diff)
        int providedParams = 0;
        if (hasPrincipal) providedParams++;
        if (hasPeriods) providedParams++;
        if (hasPayment) providedParams++;
        providedParams++; // interest завжди є

        // Для diff має бути 3 параметри (principal, periods, interest)
        // Для annuity має бути 3 параметри з 4 (один відсутній)
        if ("diff".equals(type)) {
            if (providedParams != 3) { // principal, periods, interest
                System.out.println("Incorrect parameters");
                return;
            }
            calculateDiffPayments(principal, periods, interest);
        } else if ("annuity".equals(type)) {
            if (providedParams != 3) { // повинно бути 3 з 4 (один відсутній)
                System.out.println("Incorrect parameters");
                return;
            }
            calculateAnnuity(principal, periods, interest, payment, hasPrincipal, hasPeriods, hasPayment);
        }
    }

    private static void calculateDiffPayments(double principal, double periods, double interest) {
        double monthlyRate = interest / 12 / 100;
        double totalPayment = 0;

        for (int m = 1; m <= periods; m++) {
            double diffPayment = principal / periods + monthlyRate * (principal - principal * (m - 1) / periods);
            int roundedPayment = (int) Math.ceil(diffPayment);
            System.out.println("Month " + m + ": payment is " + roundedPayment);
            totalPayment += roundedPayment;
        }

        int overpayment = (int) (totalPayment - principal);
        System.out.println("Overpayment = " + overpayment);
    }

    private static void calculateAnnuity(double principal, double periods, double interest, double payment,
                                         boolean hasPrincipal, boolean hasPeriods, boolean hasPayment) {

        double monthlyRate = interest / 12 / 100;

        if (!hasPayment) {
            // Розрахунок аннуїтетного платежу
            double power = Math.pow(1 + monthlyRate, periods);
            double annuity = principal * monthlyRate * power / (power - 1);
            int monthlyPayment = (int) Math.ceil(annuity);
            System.out.println("Your annuity payment = " + monthlyPayment + "!");
        } else if (!hasPrincipal) {
            // Розрахунок основної суми
            double power = Math.pow(1 + monthlyRate, periods);
            double calculatedPrincipal = payment * (power - 1) / (monthlyRate * power);
            int loanPrincipal = (int) Math.round(calculatedPrincipal);
            System.out.println("Your loan principal = " + loanPrincipal + "!");
        } else if (!hasPeriods) {
            // Розрахунок кількості місяців
            double numerator = Math.log(payment / (payment - monthlyRate * principal));
            double denominator = Math.log(1 + monthlyRate);
            double monthsDouble = numerator / denominator;
            int months = (int) Math.ceil(monthsDouble);

            int years = months / 12;
            int remainingMonths = months % 12;

            if (years == 0) {
                System.out.println("It will take " + remainingMonths + " month" + (remainingMonths != 1 ? "s" : "") + " to repay this loan!");
            } else if (remainingMonths == 0) {
                System.out.println("It will take " + years + " year" + (years != 1 ? "s" : "") + " to repay this loan!");
            } else {
                System.out.println("It will take " + years + " year" + (years != 1 ? "s" : "") + " and " + remainingMonths + " month" + (remainingMonths != 1 ? "s" : "") + " to repay this loan!");
            }
        }
    }
}