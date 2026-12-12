package ua.nubip.kn24003p.lab1;

import java.util.Locale;
import java.util.Scanner;

/**
 * ЛР1. Формула варіанта №2.
 * Алгоритм: вводимо x, задаємо c=1.0, обчислюємо cot(c)=cos(c)/sin(c),
 * підносимо котангенс до квадрата та додаємо дробову частину виразу.
 */
public class Lab1 {
    public static double calculate(double x, double c) {
        double cot = Math.cos(c) / Math.sin(c);
        return cot * cot + (2.0 * x * x * x + 5.0) / Math.sqrt(c + 7.0);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);
        System.out.print("Введіть x: ");
        double x = scanner.nextDouble();
        double c = 1.0;
        System.out.printf(Locale.US, "x = %.6f%nc = %.6f%nL = %.6f%n", x, c, calculate(x, c));
    }
}
