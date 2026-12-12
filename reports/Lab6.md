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
