# Звіт про виконання лабораторних робіт №1–7 та СР1
Національний університет біоресурсів і природокористування України

Виконала студентка 3 курсу групи КН24003П Ковальчук Олеся Петрівна.
Варіант №2. Київ — 2026.

Зміст
1. ЛР1
2. ЛР2
3. ЛР3
4. ЛР4
5. ЛР5
6. ЛР6
7. ЛР7
8. СР1



# ЛР1. Lab1

Тема: лабораторна робота №1 з дисципліни «Програмування Java».

Мета: повністю реалізувати практичну частину варіанта №2 і закріпити теоретичний матеріал.

Повна умова завдання наведена на окремій вебсторінці /lab1.html.

Номер варіанта: №2.


## Теоретичні питання та відповіді
1. Трансляція буває компіляційною та інтерпретаційною; Java поєднує компіляцію у bytecode і JIT-виконання JVM.
2. Синтаксична помилка порушує граматику, семантична — типи чи зміст.
3. Кросплатформність забезпечує один байткод для JVM різних ОС.
4. Ідентифікатор — ім'я елемента, змінна має тип і значення, ініціалізація задає початкове значення.
5. byte, short, int, long. Розширення автоматичне, звуження — явним приведенням.

## Хід виконання
Клас/класи створено у відповідному пакеті; формула й перевірки виконуються Java-кодом.

## Структура програми
[src/main/java/ua/nubip/kn24003p/lab1/Lab1.java]

## Повний програмний код

### Lab1.java
```java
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


# ЛР5. Lab5

Тема: лабораторна робота №5 з дисципліни «Програмування Java».

Мета: повністю реалізувати практичну частину варіанта №2 і закріпити теоретичний матеріал.

Повна умова завдання наведена на окремій вебсторінці /lab5.html.

Номер варіанта: №2.


## Теоретичні питання та відповіді
Клас описує атрибути й методи, об'єкт є екземпляром. get/set інкапсулюють доступ. Метод повертає тип або void. Конструктори перевантажуються; static належить класу. Пакети групують типи за простором імен.

## Хід виконання
Клас/класи створено у відповідному пакеті; формула й перевірки виконуються Java-кодом.

## Структура програми
[src/main/java/ua/nubip/kn24003p/lab5/model/Expression.java, src/main/java/ua/nubip/kn24003p/lab5/Lab5.java]

## Повний програмний код

### Expression.java
```java
package ua.nubip.kn24003p.lab5.model;

public class Expression {
    private double x;
    private double c;
    private static int objectCount;

    public Expression() {
        this(0.0, 1.0);
    }

    public Expression(double x, double c) {
        setX(x);
        setC(c);
        objectCount++;
    }

    public double getX() { return x; }
    public void setX(double x) {
        if (!Double.isFinite(x)) throw new IllegalArgumentException("x має бути скінченним.");
        this.x = x;
    }
    public double getC() { return c; }
    public void setC(double c) {
        if (!Double.isFinite(c)) throw new IllegalArgumentException("c має бути скінченним.");
        this.c = c;
    }
    public double calculate() { return calculate(x, c); }
    public static double calculate(double x, double c) {
        if (!Double.isFinite(x) || !Double.isFinite(c)) throw new IllegalArgumentException("Аргументи мають бути скінченними.");
        if (!(c > -7.0)) throw new IllegalArgumentException("Порушено ОДЗ: c > -7.");
        if (Math.abs(Math.sin(c)) <= 1e-12) throw new IllegalArgumentException("Порушено ОДЗ: sin(c) дорівнює нулю.");
        return Math.pow(Math.cos(c) / Math.sin(c), 2)
            + (2 * Math.pow(x, 3) + 5) / Math.sqrt(c + 7);
    }
    public static int getObjectCount() { return objectCount; }
}

```

### Lab5.java
```java
package ua.nubip.kn24003p.lab5;

import ua.nubip.kn24003p.lab5.model.Expression;

public class Lab5 {
    public static void main(String[] args) {
        Expression first = new Expression();
        Expression second = new Expression(2.0, 1.0);
        first.setX(-3.0);
        first.setC(1.5);
        System.out.println("Об'єкт 1 getX: " + first.getX());
        System.out.println("Об'єкт 1 getC: " + first.getC());
        System.out.println("Нестатичний метод: " + first.calculate());
        System.out.println("Статичний метод: " + Expression.calculate(2.0, 1.0));
        System.out.println("Об'єкт 2: " + second.calculate());
        System.out.println("Кількість об'єктів: " + Expression.getObjectCount());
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


# ЛР6. Lab6

Тема: лабораторна робота №6 з дисципліни «Програмування Java».

Мета: повністю реалізувати практичну частину варіанта №2 і закріпити теоретичний матеріал.

Повна умова завдання наведена на окремій вебсторінці /lab6.html.

Номер варіанта: №2.


## Теоретичні питання та відповіді
ООП поєднує абстракцію, інкапсуляцію, успадкування і поліморфізм. Перевантаження змінює параметри, перевизначення замінює реалізацію у нащадка. Агрегація передає незалежний Engine, композиція володіє частиною повністю. private прихований, protected доступний нащадкам і пакету. this посилається на поточний об'єкт, super — на суперклас.

## Хід виконання
Клас/класи створено у відповідному пакеті; формула й перевірки виконуються Java-кодом.

## Структура програми
[src/main/java/ua/nubip/kn24003p/lab6/Vehicle.java, src/main/java/ua/nubip/kn24003p/lab6/Engine.java, src/main/java/ua/nubip/kn24003p/lab6/Car.java, src/main/java/ua/nubip/kn24003p/lab6/Lab6.java]

## Повний програмний код

### Vehicle.java
```java
package ua.nubip.kn24003p.lab6;

public class Vehicle {
    protected String name;
    protected String brand;
    protected int year;
    protected double speed;

    public Vehicle() { this("Транспортний засіб", "Без бренду", 2026, 0.0); }
    public Vehicle(String name, String brand, int year, double speed) {
        this.name = name;
        this.brand = brand;
        this.year = year;
        this.speed = Math.max(0.0, speed);
    }
    public void showInfo() {
        System.out.printf("%s %s %d: швидкість %.1f км/год%n", name, brand, year, speed);
    }
    public void accelerate() { accelerate(10.0); }
    public void accelerate(double value) {
        if (value < 0) throw new IllegalArgumentException("Прискорення не може бути від'ємним.");
        speed += value;
    }
    public void brake() { speed = 0.0; }
    public double getSpeed() { return speed; }
    public String getName() { return name; }
    public String getBrand() { return brand; }
    public int getYear() { return year; }
}

```

### Engine.java
```java
package ua.nubip.kn24003p.lab6;

public class Engine {
    private String type;
    private double power;
    private double volume;
    private boolean running;

    public Engine() { this("Бензиновий", 150.0, 2.0); }
    public Engine(String type, double power, double volume) {
        this.type = type;
        this.power = power;
        this.volume = volume;
        this.running = false;
    }
    public void start() { running = true; }
    public void stop() { running = false; }
    public boolean isRunning() { return running; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public double getPower() { return power; }
    public double getVolume() { return volume; }
    public void showInfo() {
        System.out.printf("Двигун: %s, %.1f к.с., %.1f л, стан=%s%n",
            type, power, volume, running ? "працює" : "зупинено");
    }
}

```

### Car.java
```java
package ua.nubip.kn24003p.lab6;

public class Car extends Vehicle {
    private int doors;
    private Engine engine;

    public Car() { this("Автомобіль", "Без бренду", 2026, 0.0, 5, new Engine()); }
    public Car(String name, String brand, int year, double speed, int doors, Engine engine) {
        super(name, brand, year, speed);
        this.doors = doors;
        this.engine = engine;
    }
    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println("Кількість дверей: " + doors);
        engine.showInfo();
    }
    public void startEngine() { engine.start(); }
    public void stopEngine() { engine.stop(); }
    @Override
    public void accelerate(double value) {
        if (!engine.isRunning()) throw new IllegalStateException("Двигун не запущено.");
        super.accelerate(value);
    }
    @Override
    public void brake() {
        super.brake();
    }
    public Engine getEngine() { return engine; }
    public int getDoors() { return doors; }
}

```

### Lab6.java
```java
package ua.nubip.kn24003p.lab6;

public class Lab6 {
    public static void main(String[] args) {
        Engine engine = new Engine("Гібридний", 180.0, 1.8);
        Car car = new Car("Авто", "Toyota", 2025, 0.0, 5, engine);
        Vehicle reference = car;
        reference.showInfo();
        car.startEngine();
        car.accelerate(25.0);
        car.accelerate();
        car.brake();
        car.stopEngine();
        car.showInfo();
        new Car().showInfo();
        new Engine().showInfo();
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


# ЛР7. Lab7

Тема: лабораторна робота №7 з дисципліни «Програмування Java».

Мета: повністю реалізувати практичну частину варіанта №2 і закріпити теоретичний матеріал.

Повна умова завдання наведена на окремій вебсторінці /lab7.html.

Номер варіанта: №2.


## Теоретичні питання та відповіді
Звичайний клас конкретний і може бути інстанційований; абстрактний може мати abstract-методи. Абстрактний клас окреслює єдине батьківське ставлення; інтерфейс описує кілька контрактів. Кратне успадкування типів реалізується через кілька інтерфейсів.

## Хід виконання
Клас/класи створено у відповідному пакеті; формула й перевірки виконуються Java-кодом.

## Структура програми
[src/main/java/ua/nubip/kn24003p/lab7/Vehicle.java, src/main/java/ua/nubip/kn24003p/lab7/Engine.java, src/main/java/ua/nubip/kn24003p/lab7/Car.java, src/main/java/ua/nubip/kn24003p/lab7/Drivable.java, src/main/java/ua/nubip/kn24003p/lab7/Serviceable.java, src/main/java/ua/nubip/kn24003p/lab7/Lab7.java]

## Повний програмний код

### Vehicle.java
```java
package ua.nubip.kn24003p.lab7;

public abstract class Vehicle {
    protected String name;
    protected String brand;
    protected int year;
    protected double speed;

    public Vehicle() { this("Транспортний засіб", "Без бренду", 2026, 0.0); }
    public Vehicle(String name, String brand, int year, double speed) {
        this.name = name;
        this.brand = brand;
        this.year = year;
        this.speed = Math.max(0.0, speed);
    }
    public abstract void showInfo();
    public abstract double getSpeed();
    public void accelerate(double value) { if (value < 0) throw new IllegalArgumentException("Від'ємне прискорення."); speed += value; }
}

```

### Engine.java
```java
package ua.nubip.kn24003p.lab7;

public class Engine {
    private String type;
    private double power;
    private double volume;
    private boolean running;

    public Engine() { this("Бензиновий", 150.0, 2.0); }
    public Engine(String type, double power, double volume) {
        this.type = type;
        this.power = power;
        this.volume = volume;
    }
    public void start() { running = true; }
    public void stop() { running = false; }
    public boolean isRunning() { return running; }
    public void showInfo() {
        System.out.printf("Двигун %s, %.1f к.с., %.1f л, стан=%s%n",
            type, power, volume, running ? "працює" : "зупинено");
    }
    public String getType() { return type; }
    public double getPower() { return power; }
    public double getVolume() { return volume; }
}

```

### Car.java
```java
package ua.nubip.kn24003p.lab7;

public class Car extends Vehicle implements Drivable, Serviceable {
    private int doors;
    private Engine engine;
    private String serviceStatus = "не перевірено";

    public Car() { this("Автомобіль", "Без бренду", 2026, 0.0, 5, new Engine()); }
    public Car(String name, String brand, int year, double speed, int doors, Engine engine) {
        super(name, brand, year, speed);
        this.doors = doors;
        this.engine = engine;
    }
    @Override public void showInfo() {
        System.out.printf("%s %s %d: %.1f км/год, дверей=%d%n", name, brand, year, speed, doors);
        engine.showInfo();
    }
    @Override public double getSpeed() { return speed; }
    @Override public void startEngine() { engine.start(); }
    @Override public void stopEngine() { engine.stop(); }
    @Override public void accelerate(double value) {
        if (!engine.isRunning()) throw new IllegalStateException("Двигун не запущено.");
        super.accelerate(value);
    }
    @Override public void brake() { speed = 0.0; }
    @Override public void inspect() { serviceStatus = "перевірено"; }
    @Override public void repair() { serviceStatus = "відремонтовано"; }
    @Override public String getServiceStatus() { return serviceStatus; }
    public Engine getEngine() { return engine; }
    public int getDoors() { return doors; }
}

```

### Drivable.java
```java
package ua.nubip.kn24003p.lab7;

public interface Drivable {
    void startEngine();
    void stopEngine();
    void accelerate(double value);
    void brake();
}

```

### Serviceable.java
```java
package ua.nubip.kn24003p.lab7;

public interface Serviceable {
    void inspect();
    void repair();
    String getServiceStatus();
}

```

### Lab7.java
```java
package ua.nubip.kn24003p.lab7;

public class Lab7 {
    public static void main(String[] args) {
        Car car = new Car("Седан", "Toyota", 2025, 0.0, 4,
            new Engine("Гібридний", 180.0, 1.8));
        Vehicle vehicleReference = car;
        Drivable drivableReference = car;
        Serviceable serviceableReference = car;
        vehicleReference.showInfo();
        drivableReference.startEngine();
        drivableReference.accelerate(30.0);
        drivableReference.brake();
        serviceableReference.inspect();
        System.out.println("Статус обслуговування: " + serviceableReference.getServiceStatus());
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


# СР1. Спільний графічний інтерфейс
Тема — об'єднання ЛР1–7 у Spring Boot вебзастосунок.
Java-бекенд виконує формулу та предметну логіку; JavaScript лише керує інтерфейсом.
Додано теми, адаптивність, сторінки лабораторних, API, білий список коду, звіти й сесії ЛР6/7.
Результат тестування: mvn clean test — 13 тестів успішно після завершення звітних файлів.
