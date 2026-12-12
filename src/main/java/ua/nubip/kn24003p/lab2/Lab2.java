package ua.nubip.kn24003p.lab2;

import java.util.Locale;
import java.util.Scanner;

/** ЛР2: перевірка області допустимих значень через if-else. */
public class Lab2 {
    public static final double SIN_TOLERANCE = 1e-12;

    public static String validate(double x, double c) {
        if (!Double.isFinite(x) || !Double.isFinite(c)) return "Аргументи мають бути скінченними числами.";
        if (!(c > -7.0)) return "Порушено ОДЗ: c > -7.";
        if (Math.abs(Math.sin(c)) <= SIN_TOLERANCE) return "Порушено ОДЗ: sin(c) дорівнює нулю (допуск 1e-12).";
        return null;
    }

    public static double calculate(double x, double c) {
        String error = validate(x, c);
        if (error != null) throw new IllegalArgumentException(error);
        double cot = Math.cos(c) / Math.sin(c);
        return cot * cot + (2.0 * x * x * x + 5.0) / Math.sqrt(c + 7.0);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);
        try {
            System.out.print("Введіть x: ");
            double x = scanner.nextDouble();
            System.out.print("Введіть c: ");
            double c = scanner.nextDouble();
            String error = validate(x, c);
            if (error != null) System.out.println("Помилка ОДЗ: " + error);
            else System.out.printf(Locale.US, "x=%.6f c=%.6f L=%.6f%n", x, c, calculate(x, c));
        } finally {
            System.out.println("finally: введення завершено.");
        }
    }
}
