package ua.nubip.kn24003p.lab3;

import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

/** ЛР3: винятки для букв, порожнього введення, числових значень і ОДЗ. */
public class Lab3 {
    public static double calculate(String xText, String cText) {
        if (xText == null || xText.trim().isEmpty() || cText == null || cText.trim().isEmpty())
            throw new IllegalArgumentException("Порожнє введення аргументу.");
        double x;
        double c;
        try {
            x = Double.parseDouble(xText.trim());
            c = Double.parseDouble(cText.trim());
        } catch (NumberFormatException e) {
            throw new NumberFormatException("Некоректне число: очікується десяткове число.");
        }
        if (!Double.isFinite(x) || !Double.isFinite(c))
            throw new IllegalArgumentException("Аргументи не можуть бути NaN або Infinity.");
        if (!(c > -7.0)) throw new IllegalArgumentException("Порушено ОДЗ: c > -7.");
        if (Math.abs(Math.sin(c)) <= 1e-12) throw new IllegalArgumentException("Порушено ОДЗ: sin(c) дорівнює нулю.");
        double cot = Math.cos(c) / Math.sin(c);
        return cot * cot + (2.0 * x * x * x + 5.0) / Math.sqrt(c + 7.0);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);
        try {
            System.out.print("Введіть x: ");
            String x = scanner.nextLine();
            if (x.trim().isEmpty()) throw new IllegalArgumentException("Порожнє введення x.");
            System.out.print("Введіть c: ");
            String c = scanner.nextLine();
            if (c.trim().isEmpty()) throw new IllegalArgumentException("Порожнє введення c.");
            System.out.printf(Locale.US, "Результат L = %.6f%n", calculate(x, c));
        } catch (InputMismatchException e) {
            System.out.println("catch InputMismatchException: замість числа введено інший тип.");
        } catch (NumberFormatException e) {
            System.out.println("catch NumberFormatException: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("catch IllegalArgumentException: " + e.getMessage());
        } finally {
            System.out.println("finally: виконано завершальну дію.");
        }
    }
}
