package ua.nubip.kn24003p.lab4;

import java.util.ArrayList;
import java.util.List;

public final class Lab4For {
    public static final double START = -15.0;
    public static final double END = 7.2;
    public static final double STEP = 0.6;
    public static final int ITERATIONS = 38;

    public record Row(int iteration, double x, double c, double result, String status) {}

    public static List<Row> calculate(double c) {
        List<Row> rows = new ArrayList<>();
        for (int i = 0; i < ITERATIONS; i++) {
            double x = START + i * STEP;
            String error = validate(x, c);
            if (error != null) rows.add(new Row(i + 1, x, c, Double.NaN, "ПРОПУСК: " + error));
            else rows.add(new Row(i + 1, x, c, formula(x, c), "ВИКОНАНО"));
        }
        return rows;
    }

    public static String validate(double x, double c) {
        if (!Double.isFinite(x) || !Double.isFinite(c)) return "аргумент не скінченний";
        if (!(c > -7.0)) return "c <= -7";
        if (Math.abs(Math.sin(c)) <= 1e-12) return "sin(c) близький до нуля";
        return null;
    }

    public static double formula(double x, double c) {
        return Math.pow(Math.cos(c) / Math.sin(c), 2)
            + (2 * Math.pow(x, 3) + 5) / Math.sqrt(c + 7);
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
            System.out.println("finally: цикл for завершено.");
        }
    }
}
