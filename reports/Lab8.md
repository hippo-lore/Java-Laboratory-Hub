# ЛР8. Масиви

Тема: лабораторна робота №8 другого модуля, варіант №2 — Транспортний засіб.

Мета: реалізувати практичну частину ЛР8 з повною Java-логікою та вебінтерфейсом.

Повна умова наведена на окремій сторінці /lab8.html.


## Теоретична частина
1. Масив — упорядкована структура фіксованої довжини.
2. П'ятий елемент має індекс 4.
3. Розмір визначає атрибут length.
4. Елементи масиву можуть бути primitive або reference типами.

## Хід виконання
- `src/main/java/ua/nubip/kn24003p/lab8/Vehicle.java`
- `src/main/java/ua/nubip/kn24003p/lab8/VehicleCollection.java`
- `src/main/java/ua/nubip/kn24003p/lab8/Lab8.java`

## Повний програмний код

### Vehicle.java
```java
package ua.nubip.kn24003p.lab8;

import java.io.Serializable;
import java.util.Objects;

/**
 * Модель транспортного засобу для лабораторних робіт другого модуля.
 * Клас містить марку, модель, рік випуску та максимальну швидкість.
 */
public class Vehicle implements Serializable {
    private Long id;
    private String brand;
    private String model;
    private int productionYear;
    private int maxSpeed;

    /** Створює порожній об'єкт для редагування та введення даних. */
    public Vehicle() {}

    /**
     * Створює транспортний засіб із усіма основними полями.
     * @param brand марка транспортного засобу
     * @param model модель транспортного засобу
     * @param productionYear рік випуску
     * @param maxSpeed максимальна швидкість у км/год
     * @throws IllegalArgumentException якщо числові поля виходять за допустимі межі
     */
    public Vehicle(String brand, String model, int productionYear, int maxSpeed) {
        setBrand(brand);
        setModel(model);
        setProductionYear(productionYear);
        setMaxSpeed(maxSpeed);
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getBrand() { return brand; }
    public void setBrand(String brand) {
        if (brand == null || brand.trim().isEmpty()) throw new IllegalArgumentException("Марка не може бути порожньою.");
        this.brand = brand.trim();
    }
    public String getModel() { return model; }
    public void setModel(String model) {
        if (model == null || model.trim().isEmpty()) throw new IllegalArgumentException("Модель не може бути порожньою.");
        this.model = model.trim();
    }
    public int getProductionYear() { return productionYear; }
    public void setProductionYear(int productionYear) {
        if (productionYear < 1886 || productionYear > 2100) throw new IllegalArgumentException("Рік має бути від 1886 до 2100.");
        this.productionYear = productionYear;
    }
    public int getMaxSpeed() { return maxSpeed; }
    public void setMaxSpeed(int maxSpeed) {
        if (maxSpeed < 1 || maxSpeed > 1000) throw new IllegalArgumentException("Максимальна швидкість має бути від 1 до 1000 км/год.");
        this.maxSpeed = maxSpeed;
    }

    @Override
    public String toString() {
        return brand + " " + model + " (" + productionYear + "), " + maxSpeed + " км/год";
    }
    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (!(object instanceof Vehicle vehicle)) return false;
        return Objects.equals(id, vehicle.id) && Objects.equals(brand, vehicle.brand)
            && Objects.equals(model, vehicle.model) && productionYear == vehicle.productionYear
            && maxSpeed == vehicle.maxSpeed;
    }
    @Override
    public int hashCode() { return Objects.hash(id, brand, model, productionYear, maxSpeed); }
}

```

### VehicleCollection.java
```java
package ua.nubip.kn24003p.lab8;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/** Агрегований контейнер масиву транспортних засобів для ЛР8 та наступних лабораторних. */
public class VehicleCollection {
    private final Vehicle[] vehicles;

    /**
     * Створює масив транспортних засобів.
     * @param vehicles початковий масив; не повинен бути порожнім для демонстраційних операцій
     */
    public VehicleCollection(Vehicle[] vehicles) {
        if (vehicles == null) throw new IllegalArgumentException("Масив не може бути null.");
        this.vehicles = vehicles.clone();
    }

    /** @return справжню копію масиву для запобігання зовнішній зміни агрегованого стану */
    public Vehicle[] getVehicles() { return vehicles.clone(); }
    /** @return кількість елементів масиву */
    public int size() { return vehicles.length; }
    /** Виводить усі елементи масиву у переданий список рядків. */
    public List<String> printAll() {
        List<String> result = new ArrayList<>();
        for (int i = 0; i < vehicles.length; i++) result.add(i + ": " + vehicles[i]);
        return result;
    }
    /**
     * Редагує обраний елемент масиву.
     * @param index індекс елемента
     * @param vehicle новий об'єкт транспортного засобу
     * @throws IndexOutOfBoundsException якщо індекс поза межами масиву
     */
    public void edit(int index, Vehicle vehicle) {
        if (index < 0 || index >= vehicles.length) throw new IndexOutOfBoundsException("Індекс поза межами масиву.");
        vehicles[index] = vehicle;
    }
    /** Фільтрує транспортні засоби за мінімальною максимальною швидкістю. */
    public Vehicle[] filterByMaxSpeed(int minimumSpeed) {
        return java.util.Arrays.stream(vehicles).filter(v -> v != null && v.getMaxSpeed() >= minimumSpeed).toArray(Vehicle[]::new);
    }
    /** Сортує масив за числовим полем за зростанням або спаданням. */
    public void sortByMaxSpeed(boolean ascending) {
        java.util.Arrays.sort(vehicles, Comparator.comparingInt(Vehicle::getMaxSpeed));
        if (!ascending) java.util.Arrays.sort(vehicles, Comparator.comparingInt(Vehicle::getMaxSpeed).reversed());
    }
    /** Сортує за роком випуску у заданому напрямку. */
    public void sortByYear(boolean ascending) {
        java.util.Arrays.sort(vehicles, ascending
            ? Comparator.comparingInt(Vehicle::getProductionYear)
            : Comparator.comparingInt(Vehicle::getProductionYear).reversed());
    }

    /** Створює масив із не менше ніж десяти елементів для демонстрації ЛР8. */
    public static Vehicle[] demoVehicles() {
        return new Vehicle[]{
            new Vehicle("Toyota","Corolla",2022,180),
            new Vehicle("Tesla","Model 3",2023,225),
            new Vehicle("BMW","X5",2021,250),
            new Vehicle("Volkswagen","Golf",2020,220),
            new Vehicle("Ford","Focus",2019,210),
            new Vehicle("Mercedes-Benz","C-Class",2024,250),
            new Vehicle("Audi","A4",2022,240),
            new Vehicle("Volvo","XC60",2023,230),
            new Vehicle("Skoda","Octavia",2021,215),
            new Vehicle("Honda","Civic",2020,200)
        };
    }
}

```

### Lab8.java
```java
package ua.nubip.kn24003p.lab8;

import java.util.Scanner;

/** Консольна демонстрація масивів транспортних засобів ЛР8. */
public class Lab8 {
    public static void main(String[] args) {
        VehicleCollection collection = new VehicleCollection(VehicleCollection.demoVehicles());
        collection.printAll().forEach(System.out::println);
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.print("Номер елемента для редагування (0-9): ");
            int index = scanner.nextInt();
            System.out.print("Нова максимальна швидкість: ");
            int speed = scanner.nextInt();
            Vehicle selected = collection.getVehicles()[index];
            selected.setMaxSpeed(speed);
            collection.edit(index, selected);
            collection.sortByMaxSpeed(true);
            System.out.println("Після сортування:");
            collection.printAll().forEach(System.out::println);
        } catch (Exception exception) {
            System.out.println("Помилка: " + exception.getMessage());
        } finally {
            scanner.close();
        }
    }
}

```

## Пояснення коду

Кожна операція виконується Java-класами і REST-контролером, а JavaScript лише відображає дані у таблиці.

## Результати фактичного тестування

Покриття перевіряє масиви, сортування, пошук, regex, файли, H2 CRUD і доступність API.

## Приклад виконання

Для ЛР10 приклад містить 10 записів формату марка|модель|рік|максимальна швидкість.

## Висновок

Лабораторна ЛР8 реалізована в окремому пакеті та інтегрована у загальний застосунок.

Посилання на GitHub: https://github.com/hippo-lore/Java-Laboratory-Hub
