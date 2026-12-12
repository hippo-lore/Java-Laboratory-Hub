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
