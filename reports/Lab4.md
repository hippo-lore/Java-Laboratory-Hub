# ЛР4. Lab4

Тема: лабораторна робота №4 з дисципліни «Програмування Java».

Мета: повністю реалізувати практичну частину варіанта №2 і закріпити теоретичний матеріал.

Повна умова завдання наведена на окремій вебсторінці /lab4.html.

Номер варіанта: №2.


## Теоретичні питання та відповіді
Цикл for узгоджує лічильник і умову в заголовку; while перевіряє умову перед кожним кроком. continue пропускає ітерацію, лічильник while змінюється явно.

## Хід виконання
Клас/класи створено у відповідному пакеті; формула й перевірки виконуються Java-кодом.

## Структура програми
[src/main/java/ua/nubip/kn24003p/lab4/Lab4For.java, src/main/java/ua/nubip/kn24003p/lab4/Lab4While.java]

## Повний програмний код

### Lab4For.java
```java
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

```

### Lab4While.java
```java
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
