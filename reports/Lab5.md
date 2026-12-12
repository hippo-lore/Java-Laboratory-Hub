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
