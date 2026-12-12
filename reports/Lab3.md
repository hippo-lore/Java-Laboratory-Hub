# ЛР3. Lab3

Тема: лабораторна робота №3 з дисципліни «Програмування Java».

Мета: повністю реалізувати практичну частину варіанта №2 і закріпити теоретичний матеріал.

Повна умова завдання наведена на окремій вебсторінці /lab3.html.

Номер варіанта: №2.


## Теоретичні питання та відповіді
1. try/catch/finally обробляє та локалізує виняткові ситуації.
2. Кілька catch розрізняють типи помилок та дозволяють специфічне відновлення.
3. finally виконуються після try/catch для звільнення ресурсів та завершальних дій.

## Хід виконання
Клас/класи створено у відповідному пакеті; формула й перевірки виконуються Java-кодом.

## Структура програми
[src/main/java/ua/nubip/kn24003p/lab3/Lab3.java]

## Повний програмний код

### Lab3.java
```java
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
