package ua.nubip.kn24003p.lab4;

import java.util.ArrayList;
import java.util.List;

public final class Lab4While {
    public record Row(int iteration, double x, double c, double result, String status) {}

    public static List<Row> calculate(double c) {
        List<Row> rows = new ArrayList<>();
        int i = 0;
        while (i < Lab4For.ITERATIONS) {
            double x = Lab4For.START + i * Lab4For.STEP;
            String error = Lab4For.validate(x, c);
            if (error != null) rows.add(new Row(i + 1, x, c, Double.NaN, "ПРОПУСК: " + error));
            else rows.add(new Row(i + 1, x, c, Lab4For.formula(x, c), "ВИКОНАНО"));
            i++;
        }
        return rows;
    }

    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in).useLocale(java.util.Locale.US);
        try {
            System.out.print("Введіть c: ");
            double c = scanner.nextDouble();
            for (Row row : calculate(c)) System.out.printf(java.util.Locale.US,
                "%d | x=%.6f | c=%.6f | L=%s | %s%n", row.iteration(), row.x(), row.c(),
                Double.isNaN(row.result()) ? "-" : String.format(java.util.Locale.US, "%.6f", row.result()), row.status());
        } catch (java.util.InputMismatchException e) {
            System.out.println("Помилка введення: очікується число.");
        } finally {
            System.out.println("finally: цикл while завершено.");
        }
    }
}
