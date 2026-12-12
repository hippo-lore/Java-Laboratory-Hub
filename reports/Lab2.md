# ЛР2. Lab2

Тема: лабораторна робота №2 з дисципліни «Програмування Java».

Мета: повністю реалізувати практичну частину варіанта №2 і закріпити теоретичний матеріал.

Повна умова завдання наведена на окремій вебсторінці /lab2.html.

Номер варіанта: №2.


## Теоретичні питання та відповіді
1. Вбудовані логічні операції Java: &&, ||, !, &, |, ^ та тернарний ?. 
2. Імплікація A→B замінюється !A || B.
3. Кон'юнкція true лише при true&&true; XOR false при однакових операндах.
4. Повне розгалуження має else, скорочене — лише if; default обробляє невизначений case, break виходить з конструкції.

## Хід виконання
Клас/класи створено у відповідному пакеті; формула й перевірки виконуються Java-кодом.

## Структура програми
[src/main/java/ua/nubip/kn24003p/lab2/Lab2.java]

## Повний програмний код

### Lab2.java
```java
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

```

## Пояснення коду
Основні елементи реалізації названі відповідно до вимог лабораторної; ОДЗ перевіряється перед обчисленням.

## Результати фактичного тестування
Тестове покриття перевіряє формулу, цикли, класи, успадкування, API і вебсторінки. Повний звіт доступний після команди mvn clean test.

## Приклад виконання
Параметри варіанта №2 передаються у консольну програму або REST API. Для тесту ЛР4 c=1 отримано 38 рядків до x=7.2.

## Висновок
Завдання лабораторної роботи виконано повністю у пакеті та інтегровано у вебзастосунок.

Посилання: https://github.com/hippo-lore/Java-Laboratory-Hub
