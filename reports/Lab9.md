# ЛР9. Робота з рядками

Тема: лабораторна робота №9 другого модуля, варіант №2 — Транспортний засіб.

Мета: реалізувати практичну частину ЛР9 з повною Java-логікою та вебінтерфейсом.

Повна умова наведена на окремій сторінці /lab9.html.


## Теоретична частина
String порівнюється і фільтрується у Java; регекс компілюється Pattern і перевіряється Matcher. Некоректний вираз перехоплюється через PatternSyntaxException.

## Хід виконання
- `src/main/java/ua/nubip/kn24003p/lab9/VehicleOperations.java`
- `src/main/java/ua/nubip/kn24003p/lab9/Lab9.java`

## Повний програмний код

### VehicleOperations.java
```java
package ua.nubip.kn24003p.lab9;

import ua.nubip.kn24003p.lab8.Vehicle;
import java.util.Arrays;
import java.util.Comparator;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/** Операції роботи з рядками та пошуку для масиву транспортних засобів. */
public class VehicleOperations {
    /**
     * Сортує транспортні засоби за маркою й, за рівності, за моделлю.
     * @param vehicles масив для сортування
     * @param ascending true для напрямку А-Я
     * @throws IllegalArgumentException якщо масив має null-елемент
     */
    public static void sortByBrand(Vehicle[] vehicles, boolean ascending) {
        validateArray(vehicles);
        Arrays.sort(vehicles, ascending
            ? Comparator.comparing(Vehicle::getBrand, String.CASE_INSENSITIVE_ORDER)
                .thenComparing(Vehicle::getModel, String.CASE_INSENSITIVE_ORDER)
            : Comparator.comparing(Vehicle::getBrand, String.CASE_INSENSITIVE_ORDER)
                .thenComparing(Vehicle::getModel, String.CASE_INSENSITIVE_ORDER).reversed());
    }
    /** Пошук підрядка у марці або моделі без урахування регістру. */
    public static Vehicle[] search(Vehicle[] vehicles, String text) {
        validateArray(vehicles);
        if (text == null || text.trim().isEmpty()) return Arrays.copyOf(vehicles, vehicles.length);
        String needle=text.trim().toLowerCase();
        return Arrays.stream(vehicles).filter(v -> v.getBrand().toLowerCase().contains(needle)
            || v.getModel().toLowerCase().contains(needle)).toArray(Vehicle[]::new);
    }
    /**
     * Фільтрує масив регулярним виразом за рядком "марка модель".
     * @throws IllegalArgumentException якщо регулярний вираз некоректний
     */
    public static Vehicle[] filterByRegex(Vehicle[] vehicles, String regex) {
        validateArray(vehicles);
        if (regex == null || regex.trim().isEmpty()) throw new IllegalArgumentException("Регулярний вираз порожній.");
        try {
            Pattern pattern=Pattern.compile(regex, Pattern.CASE_INSENSITIVE);
            return Arrays.stream(vehicles).filter(v -> pattern.matcher(v.getBrand()+" "+v.getModel()).find()).toArray(Vehicle[]::new);
        } catch (PatternSyntaxException exception) {
            throw new IllegalArgumentException("Некоректний регулярний вираз: " + exception.getDescription(), exception);
        }
    }
    /** @return транспортний засіб із найменшою швидкістю або null для порожнього масиву */
    public static Vehicle findMinimumSpeed(Vehicle[] vehicles) {
        if (vehicles == null || vehicles.length == 0) return null;
        Vehicle selected=null;
        for(Vehicle vehicle:vehicles) if(vehicle!=null && (selected==null || vehicle.getMaxSpeed()<selected.getMaxSpeed())) selected=vehicle;
        return selected;
    }
    /** @return транспортний засіб із найбільшою швидкістю або null для порожнього масиву */
    public static Vehicle findMaximumSpeed(Vehicle[] vehicles) {
        if (vehicles == null || vehicles.length == 0) return null;
        Vehicle selected=null;
        for(Vehicle vehicle:vehicles) if(vehicle!=null && (selected==null || vehicle.getMaxSpeed()>selected.getMaxSpeed())) selected=vehicle;
        return selected;
    }
    /** Формує текстове повідомлення про транспорт із найменшою швидкістю. */
    public static String minimumMessage(Vehicle[] vehicles) {
        Vehicle vehicle=findMinimumSpeed(vehicles);
        return vehicle==null?"Масив порожній."
            :"Найменша максимальна швидкість: "+vehicle.getBrand()+" "+vehicle.getModel()+" — "+vehicle.getMaxSpeed()+" км/год.";
    }
    /** Формує текстове повідомлення про транспорт із найбільшою швидкістю. */
    public static String maximumMessage(Vehicle[] vehicles) {
        Vehicle vehicle=findMaximumSpeed(vehicles);
        return vehicle==null?"Масив порожній."
            :"Найбільша максимальна швидкість: "+vehicle.getBrand()+" "+vehicle.getModel()+" — "+vehicle.getMaxSpeed()+" км/год.";
    }
    private static void validateArray(Vehicle[] vehicles) {
        if (vehicles==null) throw new IllegalArgumentException("Масив не може бути null.");
        if (Arrays.stream(vehicles).anyMatch(v -> v==null)) throw new IllegalArgumentException("Масив містить порожній елемент.");
    }
}

```

### Lab9.java
```java
package ua.nubip.kn24003p.lab9;

import ua.nubip.kn24003p.lab8.Vehicle;
import ua.nubip.kn24003p.lab8.VehicleCollection;
import java.util.Arrays;
import java.util.Scanner;

/** Консольна демонстрація рядкових операцій ЛР9. */
public class Lab9 {
    public static void main(String[] args) {
        Vehicle[] vehicles=VehicleCollection.demoVehicles();
        Scanner scanner=new Scanner(System.in);
        try {
            VehicleOperations.sortByBrand(vehicles,true);
            System.out.println("Сортування марки А-Я:");
            Arrays.stream(vehicles).forEach(System.out::println);
            System.out.print("Введіть пошуковий текст: ");
            String text=scanner.nextLine();
            Arrays.stream(VehicleOperations.search(vehicles,text)).forEach(System.out::println);
            System.out.println(VehicleOperations.minimumMessage(vehicles));
            System.out.println(VehicleOperations.maximumMessage(vehicles));
        } catch (Exception exception) {
            System.out.println("Помилка: "+exception.getMessage());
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

Лабораторна ЛР9 реалізована в окремому пакеті та інтегрована у загальний застосунок.

Посилання на GitHub: https://github.com/hippo-lore/Java-Laboratory-Hub
