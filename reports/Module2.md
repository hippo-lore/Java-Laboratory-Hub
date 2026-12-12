# Модуль 2. ЛР8–11 та СР2

Національний університет біоресурсів і природокористування України
Ковальчук Олеся Петрівна, КН24003П, варіант №2.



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


# ЛР10. Робота з файлами

Тема: лабораторна робота №10 другого модуля, варіант №2 — Транспортний засіб.

Мета: реалізувати практичну частину ЛР10 з повною Java-логікою та вебінтерфейсом.

Повна умова наведена на окремій сторінці /lab10.html.


## Теоретична частина
Java I/O використовує потоки вводу-виводу й try-with-resources. Власний бінарний формат перевіряє заголовок, кількість, довжину полів і розмір. ObjectInputStream довільних об'єктів не використовується.

## Хід виконання
- `src/main/java/ua/nubip/kn24003p/lab10/VehicleFileService.java`
- `src/main/java/ua/nubip/kn24003p/lab10/Lab10.java`

## Повний програмний код

### VehicleFileService.java
```java
package ua.nubip.kn24003p.lab10;

import ua.nubip.kn24003p.lab8.Vehicle;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/** Сервіс читання текстового й бінарного представлення транспортних засобів. */
public class VehicleFileService {
    public static final int MAX_RECORDS = 1000;

    /**
     * Розбирає текстові рядки формату brand|model|year|maxSpeed.
     * @param text текстовий вміст файлу
     * @return масив Java-об'єктів Vehicle
     * @throws IllegalArgumentException якщо структура рядка чи числові поля некоректні
     * @throws IOException якщо текст неможливо прочитати
     */
    public static Vehicle[] readText(String text) throws IOException {
        if (text == null) throw new IllegalArgumentException("Текстовий вміст не передано.");
        if (text.getBytes(StandardCharsets.UTF_8).length > 5_000_000) throw new IllegalArgumentException("Розмір текстового файлу перевищує 5 МБ.");
        try (BufferedReader reader = new BufferedReader(new java.io.StringReader(text))) {
            List<Vehicle> result = new ArrayList<>();
            String line;
            int lineNumber = 0;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                if (line.trim().isEmpty()) continue;
                String[] fields = line.split("\\|", -1);
                if (fields.length != 4) throw new IllegalArgumentException("Рядок " + lineNumber + ": очікується 4 поля, розділені |.");
                try {
                    Vehicle vehicle = new Vehicle(fields[0].trim(), fields[1].trim(),
                        Integer.parseInt(fields[2].trim()), Integer.parseInt(fields[3].trim()));
                    result.add(vehicle);
                } catch (NumberFormatException exception) {
                    throw new IllegalArgumentException("Рядок " + lineNumber + ": рік або швидкість записані не числом.", exception);
                }
            }
            if (result.isEmpty()) throw new IllegalArgumentException("Текстовий файл не містить записів.");
            if (result.size() > MAX_RECORDS) throw new IllegalArgumentException("Кількість записів перевищує " + MAX_RECORDS + ".");
            return result.toArray(Vehicle[]::new);
        }
    }

    /** Завантажує приклад файлу з ресурсів застосунку. */
    public static Vehicle[] readExample() throws IOException {
        try (InputStream input = VehicleFileService.class.getClassLoader().getResourceAsStream("vehicles.txt")) {
            if (input == null) throw new IOException("Приклад vehicles.txt не знайдено.");
            return readText(new String(input.readAllBytes(), StandardCharsets.UTF_8));
        }
    }

    /** Сортує масив за максимальною швидкістю за зростанням. */
    public static void sortBySpeed(Vehicle[] vehicles) {
        if (vehicles == null) throw new IllegalArgumentException("Масив не може бути null.");
        Arrays.sort(vehicles, Comparator.comparingInt(Vehicle::getMaxSpeed)
            .thenComparing(Vehicle::getBrand, String.CASE_INSENSITIVE_ORDER));
    }

    /**
     * Записує масив у безпечний власний бінарний формат DataOutputStream.
     * @param vehicles масив записів
     * @param path шлях цільового файлу
     * @throws IOException якщо запис неможливий
     */
    public static void writeBinary(Vehicle[] vehicles, Path path) throws IOException {
        if (vehicles == null) throw new IllegalArgumentException("Масив не може бути null.");
        if (vehicles.length > MAX_RECORDS) throw new IllegalArgumentException("Занадто багато записів.");
        try (DataOutputStream out = new DataOutputStream(new BufferedOutputStream(Files.newOutputStream(path)))) {
            out.writeInt(0x56434831);
            out.writeInt(vehicles.length);
            for (Vehicle vehicle : vehicles) {
                writeUtf(out, vehicle.getBrand());
                writeUtf(out, vehicle.getModel());
                out.writeInt(vehicle.getProductionYear());
                out.writeInt(vehicle.getMaxSpeed());
            }
        }
    }

    /**
     * Читає власний .dat-файл без Java-десеріалізації довільних об'єктів.
     * @param path шлях до файлу
     * @return масив об'єктів Vehicle
     * @throws IOException якщо структура або розмір файлу некоректні
     */
    public static Vehicle[] readBinary(Path path) throws IOException {
        long size=Files.size(path);
        if (size < 8 || size > 10_000_000) throw new IOException("Некоректний розмір бінарного файлу.");
        try (DataInputStream input = new DataInputStream(new BufferedInputStream(Files.newInputStream(path)))) {
            if (input.readInt()!=0x56434831) throw new IOException("Непідтримуваний формат або пошкоджений заголовок.");
            int count=input.readInt();
            if (count < 0 || count > MAX_RECORDS) throw new IOException("Некоректна кількість записів у файлі.");
            Vehicle[] result=new Vehicle[count];
            for(int i=0;i<count;i++) {
                String brand=readUtf(input);
                String model=readUtf(input);
                int year=input.readInt();
                int speed=input.readInt();
                try { result[i]=new Vehicle(brand,model,year,speed); }
                catch (IllegalArgumentException exception) { throw new IOException("Некоректний запис №"+i+": "+exception.getMessage(),exception); }
            }
            if (input.read()!=-1) throw new IOException("Бінарний файл містить зайві дані.");
            return result;
        }
    }

    private static void writeUtf(DataOutputStream out,String value) throws IOException {
        byte[] bytes=value.getBytes(StandardCharsets.UTF_8);
        if(bytes.length>1000) throw new IOException("Текстове поле завелике.");
        out.writeInt(bytes.length);out.write(bytes);
    }
    private static String readUtf(DataInputStream input) throws IOException {
        int length=input.readInt();
        if(length<0 || length>1000) throw new IOException("Некоректна довжина текстового поля.");
        byte[] bytes=input.readNBytes(length);
        if(bytes.length!=length) throw new IOException("Бінарний файл обрізаний.");
        return new String(bytes,StandardCharsets.UTF_8);
    }
}

```

### Lab10.java
```java
package ua.nubip.kn24003p.lab10;

import ua.nubip.kn24003p.lab8.Vehicle;
import java.nio.file.Path;
import java.util.Arrays;

/** Консольна демонстрація роботи текстових і бінарних файлів ЛР10. */
public class Lab10 {
    public static void main(String[] args) {
        try {
            Vehicle[] vehicles=VehicleFileService.readExample();
            VehicleFileService.sortBySpeed(vehicles);
            Path data=Path.of("vehicles.dat");
            VehicleFileService.writeBinary(vehicles,data);
            Vehicle[] restored=VehicleFileService.readBinary(data);
            Arrays.stream(restored).forEach(System.out::println);
        } catch (Exception exception) {
            System.out.println("Помилка файлової операції: "+exception.getMessage());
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

Лабораторна ЛР10 реалізована в окремому пакеті та інтегрована у загальний застосунок.

Посилання на GitHub: https://github.com/hippo-lore/Java-Laboratory-Hub


# ЛР11. Бази даних

Тема: лабораторна робота №11 другого модуля, варіант №2 — Транспортний засіб.

Мета: реалізувати практичну частину ЛР11 з повною Java-логікою та вебінтерфейсом.

Повна умова наведена на окремій сторінці /lab11.html.


## Теоретична частина
Реляційна таблиця vehicles містить первинний ключ і перевірки. Spring JDBC виконує параметризовані CRUD-запити. Основна БД — H2 in-memory; PostgreSQL — додатковий профіль.

## Хід виконання
- `src/main/java/ua/nubip/kn24003p/lab11/VehicleRepository.java`
- `src/main/java/ua/nubip/kn24003p/lab11/VehicleService.java`
- `src/main/java/ua/nubip/kn24003p/lab11/Lab11.java`
- `src/main/java/ua/nubip/kn24003p/api/Module2Controller.java`

## Повний програмний код

### VehicleRepository.java
```java
package ua.nubip.kn24003p.lab11;

import ua.nubip.kn24003p.lab8.Vehicle;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;

/** JDBC-сховище транспортних засобів для реляційної таблиці vehicles. */
@Repository
public class VehicleRepository {
    private final JdbcTemplate jdbc;

    /** Створює репозиторій із JdbcTemplate Spring. @param jdbc шаблон JDBC */
    public VehicleRepository(JdbcTemplate jdbc) { this.jdbc=jdbc; }

    /** @return усі записи впорядковані за id */
    public List<Vehicle> findAll() {
        return jdbc.query("SELECT id,brand,model,production_year,max_speed FROM vehicles ORDER BY id",
            (rs,n)->map(rs));
    }
    /** Пошук за маркою або моделлю. @param text текст пошуку @return збіг */
    public List<Vehicle> search(String text) {
        String needle="%"+(text==null?"":text.trim())+"%";
        return jdbc.query("SELECT id,brand,model,production_year,max_speed FROM vehicles WHERE LOWER(brand) LIKE LOWER(?) OR LOWER(model) LIKE LOWER(?) ORDER BY id",
            (rs,n)->map(rs),needle,needle);
    }
    /** Вибірка за мінімальною максимальною швидкістю. */
    public List<Vehicle> findByMinimumSpeed(int minimumSpeed) {
        return jdbc.query("SELECT id,brand,model,production_year,max_speed FROM vehicles WHERE max_speed>=? ORDER BY max_speed",
            (rs,n)->map(rs),minimumSpeed);
    }
    /** @return запис за первинним ключем або порожній список */
    public List<Vehicle> findById(long id) {
        return jdbc.query("SELECT id,brand,model,production_year,max_speed FROM vehicles WHERE id=?",(rs,n)->map(rs),id);
    }
    /** Додає новий запис і повертає його з згенерованим id. */
    public Vehicle create(Vehicle vehicle) {
        validate(vehicle);
        KeyHolder holder=new GeneratedKeyHolder();
        jdbc.update(connection->{
            PreparedStatement ps=connection.prepareStatement(
                "INSERT INTO vehicles(brand,model,production_year,max_speed) VALUES(?,?,?,?)",
                Statement.RETURN_GENERATED_KEYS);
            ps.setString(1,vehicle.getBrand());ps.setString(2,vehicle.getModel());
            ps.setInt(3,vehicle.getProductionYear());ps.setInt(4,vehicle.getMaxSpeed());
            return ps;
        },holder);
        Number key=holder.getKey();
        vehicle.setId(key==null?null:key.longValue());
        return vehicle;
    }
    /** Оновлює запис. @return true, якщо рядок оновлено */
    public boolean update(long id,Vehicle vehicle) {
        validate(vehicle);
        return jdbc.update("UPDATE vehicles SET brand=?,model=?,production_year=?,max_speed=? WHERE id=?",
            vehicle.getBrand(),vehicle.getModel(),vehicle.getProductionYear(),vehicle.getMaxSpeed(),id)>0;
    }
    /** Видаляє запис. @return true, якщо рядок видалено */
    public boolean delete(long id) { return jdbc.update("DELETE FROM vehicles WHERE id=?",id)>0; }

    private Vehicle map(java.sql.ResultSet rs) throws java.sql.SQLException {
        Vehicle vehicle=new Vehicle(rs.getString("brand"),rs.getString("model"),
            rs.getInt("production_year"),rs.getInt("max_speed"));
        vehicle.setId(rs.getLong("id"));
        return vehicle;
    }
    private void validate(Vehicle vehicle) {
        if(vehicle==null) throw new IllegalArgumentException("Запис не може бути порожнім.");
        if(vehicle.getBrand()==null||vehicle.getBrand().trim().isEmpty()) throw new IllegalArgumentException("Марка не може бути порожньою.");
        if(vehicle.getModel()==null||vehicle.getModel().trim().isEmpty()) throw new IllegalArgumentException("Модель не може бути порожньою.");
    }
}

```

### VehicleService.java
```java
package ua.nubip.kn24003p.lab11;

import ua.nubip.kn24003p.lab8.Vehicle;
import org.springframework.stereotype.Service;
import java.util.List;

/** Бізнес-рівень CRUD-операцій реляційної бази транспортних засобів. */
@Service
public class VehicleService {
    private final VehicleRepository repository;

    /** @param repository JDBC-сховище */
    public VehicleService(VehicleRepository repository){this.repository=repository;}
    /** @return усі записи */
    public List<Vehicle> findAll(){return repository.findAll();}
    /** Пошук за рядком марки або моделі. */
    public List<Vehicle> search(String text){return repository.search(text);}
    /** Вибірка за мінімальною швидкістю. */
    public List<Vehicle> minimumSpeed(int minimumSpeed){
        if(minimumSpeed<1||minimumSpeed>1000) throw new IllegalArgumentException("Швидкість має бути від 1 до 1000.");
        return repository.findByMinimumSpeed(minimumSpeed);
    }
    /** Додає валідований запис. */
    public Vehicle create(Vehicle vehicle){return repository.create(vehicle);}
    /** Редагує існуючий запис. @throws IllegalArgumentException якщо запис не знайдено */
    public Vehicle update(long id,Vehicle vehicle){
        if(!repository.update(id,vehicle)) throw new IllegalArgumentException("Запис із id="+id+" не знайдено.");
        vehicle.setId(id);return vehicle;
    }
    /** Видаляє запис. @throws IllegalArgumentException якщо запис не знайдено */
    public void delete(long id){
        if(!repository.delete(id)) throw new IllegalArgumentException("Запис із id="+id+" не знайдено.");
    }
}

```

### Lab11.java
```java
package ua.nubip.kn24003p.lab11;

/** Консольна точка входу ЛР11 показує призначення Spring JDBC модуля. */
public class Lab11 {
    /** Запускає довідкову демонстрацію модуля бази даних. */
    public static void main(String[] args) {
        System.out.println("ЛР11: JDBC CRUD транспортних засобів доступний через /api/lab11.");
        System.out.println("Основна база даних: H2 in-memory.");
    }
}

```

### Module2Controller.java
```java
package ua.nubip.kn24003p.api;

import jakarta.servlet.http.HttpSession;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import ua.nubip.kn24003p.lab8.Vehicle;
import ua.nubip.kn24003p.lab8.VehicleCollection;
import ua.nubip.kn24003p.lab9.VehicleOperations;
import ua.nubip.kn24003p.lab10.VehicleFileService;
import ua.nubip.kn24003p.lab11.VehicleService;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

/** REST API другого модуля для ЛР8–ЛР11 та СР2. */
@RestController
@RequestMapping("/api/module2")
public class Module2Controller {
    private final VehicleService vehicleService;
    public Module2Controller(VehicleService vehicleService){this.vehicleService=vehicleService;}

    /** Повертає масив демонстраційних транспортних засобів ЛР8. */
    @GetMapping("/lab8")
    public Map<String,Object> lab8(){
        Vehicle[] vehicles=VehicleCollection.demoVehicles();
        Map<String,Object> out=new LinkedHashMap<>();
        out.put("vehicles",vehicles);out.put("count",vehicles.length);
        return out;
    }
    /** Фільтрує, сортує або редагує масив ЛР8. */
    @PostMapping("/lab8/action")
    public Map<String,Object> lab8Action(@RequestBody Map<String,Object> body){
        VehicleCollection collection=new VehicleCollection(VehicleCollection.demoVehicles());
        String action=String.valueOf(body.getOrDefault("action","list"));
        if("edit".equals(action)){
            int index=Integer.parseInt(String.valueOf(body.get("index")));
            Vehicle vehicle=new Vehicle(String.valueOf(body.get("brand")),String.valueOf(body.get("model")),
                Integer.parseInt(String.valueOf(body.get("year"))),Integer.parseInt(String.valueOf(body.get("speed"))));
            collection.edit(index,vehicle);
        }else if("filter".equals(action)){
            int minimum=Integer.parseInt(String.valueOf(body.getOrDefault("minimum","200")));
            collection=new VehicleCollection(collection.filterByMaxSpeed(minimum));
        }else if("speedAsc".equals(action)){collection.sortByMaxSpeed(true);}
        else if("speedDesc".equals(action)){collection.sortByMaxSpeed(false);}
        else if("yearAsc".equals(action)){collection.sortByYear(true);}
        else if("yearDesc".equals(action)){collection.sortByYear(false);}
        Map<String,Object> out=new LinkedHashMap<>();
        out.put("vehicles",collection.getVehicles());out.put("count",collection.size());out.put("lines",collection.printAll());
        return out;
    }
    /** Виконує пошук і сортування рядкових полів ЛР9. */
    @PostMapping("/lab9/action")
    public Map<String,Object> lab9Action(@RequestBody Map<String,Object> body){
        Vehicle[] vehicles=VehicleCollection.demoVehicles();
        String action=String.valueOf(body.getOrDefault("action","brandAsc"));
        if("brandAsc".equals(action)||"brandDesc".equals(action)){
            VehicleOperations.sortByBrand(vehicles,"brandAsc".equals(action));
        }else if("search".equals(action)){
            vehicles=VehicleOperations.search(vehicles,String.valueOf(body.getOrDefault("text","")));
        }else if("regex".equals(action)){
            vehicles=VehicleOperations.filterByRegex(vehicles,String.valueOf(body.getOrDefault("regex","")));
        }
        Map<String,Object> out=new LinkedHashMap<>();
        out.put("vehicles",vehicles);out.put("count",vehicles.length);
        out.put("minimum",VehicleOperations.minimumMessage(vehicles));
        out.put("maximum",VehicleOperations.maximumMessage(vehicles));
        return out;
    }
    /** Завантажує текстовий файл і зчитує його в масив на сервері Java. */
    @PostMapping("/lab10/upload")
    public Map<String,Object> lab10Upload(@RequestParam("file") MultipartFile file,HttpSession session) throws Exception{
        if(file.isEmpty()) throw new IllegalArgumentException("Файл порожній.");
        if(file.getSize()>5_000_000) throw new IllegalArgumentException("Розмір текстового файлу перевищує 5 МБ.");
        Vehicle[] vehicles=VehicleFileService.readText(new String(file.getBytes(),StandardCharsets.UTF_8));
        session.setAttribute("lab10-vehicles",vehicles);
        return lab10Result(vehicles);
    }
    /** Завантажує приклад текстового файлу з ресурсів JAR. */
    @GetMapping("/lab10/example")
    public Map<String,Object> lab10Example(HttpSession session) throws Exception{
        Vehicle[] vehicles=VehicleFileService.readExample();
        session.setAttribute("lab10-vehicles",vehicles);
        return lab10Result(vehicles);
    }
    /** Завантажує приклад vehicles.txt на комп'ютер користувача. */
    @GetMapping("/lab10/example-file")
    public ResponseEntity<Resource> lab10ExampleFile() throws Exception{
        Vehicle[] vehicles=VehicleFileService.readExample();
        String text=Arrays.stream(vehicles).map(v->v.getBrand()+"|"+v.getModel()+"|"+v.getProductionYear()+"|"+v.getMaxSpeed())
            .collect(java.util.stream.Collectors.joining("\n"))+"\n";
        byte[] bytes=text.getBytes(StandardCharsets.UTF_8);
        return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION,
            ContentDisposition.attachment().filename("vehicles.txt").build().toString())
            .contentType(MediaType.TEXT_PLAIN).body(new ByteArrayResource(bytes));
    }
    /** Читає власний завантажений бінарний .dat-файл без десеріалізації Java-об'єктів. */
    @PostMapping("/lab10/binary-upload")
    public Map<String,Object> lab10BinaryUpload(@RequestParam("file") MultipartFile file,HttpSession session) throws Exception{
        if(file.isEmpty()) throw new IllegalArgumentException("Бінарний файл порожній.");
        if(file.getSize()>10_000_000) throw new IllegalArgumentException("Бінарний файл перевищує 10 МБ.");
        Path path=Files.createTempFile("uploaded",".dat");
        try{
            file.transferTo(path);
            Vehicle[] vehicles=VehicleFileService.readBinary(path);
            session.setAttribute("lab10-vehicles",vehicles);
            return lab10Result(vehicles);
        }finally{Files.deleteIfExists(path);}
    }
    /** Сортує масив ЛР10 за максимальною швидкістю. */
    @PostMapping("/lab10/sort")
    public Map<String,Object> lab10Sort(HttpSession session){
        Vehicle[] vehicles=(Vehicle[])session.getAttribute("lab10-vehicles");
        if(vehicles==null) throw new IllegalArgumentException("Спочатку завантажте текстові дані.");
        VehicleFileService.sortBySpeed(vehicles);
        return lab10Result(vehicles);
    }
    /** Записує поточний масив у бінарний .dat-файл і повертає завантажувані байти. */
    @GetMapping("/lab10/binary")
    public ResponseEntity<Resource> lab10Binary(HttpSession session) throws Exception{
        Vehicle[] vehicles=(Vehicle[])session.getAttribute("lab10-vehicles");
        if(vehicles==null) throw new IllegalArgumentException("Спочатку завантажте текстові дані.");
        Path path=Files.createTempFile("vehicles",".dat");
        try { VehicleFileService.writeBinary(vehicles,path);byte[] bytes=Files.readAllBytes(path);
            return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION,
                ContentDisposition.attachment().filename("vehicles.dat").build().toString())
                .contentType(MediaType.APPLICATION_OCTET_STREAM).body(new ByteArrayResource(bytes));
        }finally{Files.deleteIfExists(path);}
    }
    /** Відкриває завантажений у сесію масив або серверний приклад. */
    @PostMapping("/lab10/open")
    public Map<String,Object> lab10Open(HttpSession session){
        Vehicle[] vehicles=(Vehicle[])session.getAttribute("lab10-vehicles");
        if(vehicles==null) throw new IllegalArgumentException("Спочатку завантажте або згенеруйте дані.");
        return lab10Result(vehicles);
    }
    private Map<String,Object> lab10Result(Vehicle[] vehicles){
        Map<String,Object> out=new LinkedHashMap<>();
        out.put("vehicles",vehicles);out.put("count",vehicles.length);
        out.put("text",Arrays.stream(vehicles).map(Vehicle::toString).toList());
        return out;
    }

    /** Перегляд усіх записів таблиці vehicles. */
    @GetMapping("/lab11")
    public List<Vehicle> lab11List(){return vehicleService.findAll();}
    /** Створює запис таблиці vehicles. */
    @PostMapping("/lab11")
    public Vehicle lab11Create(@RequestBody Map<String,Object> body){
        return vehicleService.create(vehicleFromBody(body));
    }
    /** Редагує запис за id. */
    @PutMapping("/lab11/{id}")
    public Vehicle lab11Update(@PathVariable long id,@RequestBody Map<String,Object> body){
        return vehicleService.update(id,vehicleFromBody(body));
    }
    /** Видаляє запис за id. */
    @DeleteMapping("/lab11/{id}")
    public Map<String,Object> lab11Delete(@PathVariable long id){
        vehicleService.delete(id);return Map.of("message","Запис видалено.","id",id);
    }
    /** Пошук записів за маркою або моделлю. */
    @GetMapping("/lab11/search")
    public List<Vehicle> lab11Search(@RequestParam(defaultValue="") String text){return vehicleService.search(text);}
    /** Вибірка записів із мінімальною максимальною швидкістю. */
    @GetMapping("/lab11/min-speed")
    public List<Vehicle> lab11Speed(@RequestParam(defaultValue="200") int speed){return vehicleService.minimumSpeed(speed);}
    private Vehicle vehicleFromBody(Map<String,Object> body){
        Vehicle vehicle=new Vehicle(String.valueOf(body.get("brand")),String.valueOf(body.get("model")),
            Integer.parseInt(String.valueOf(body.get("productionYear"))),
            Integer.parseInt(String.valueOf(body.get("maxSpeed"))));
        if(body.get("id")!=null) vehicle.setId(Long.parseLong(String.valueOf(body.get("id"))));
        return vehicle;
    }
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String,Object>> badInput(IllegalArgumentException exception){
        return ResponseEntity.badRequest().body(Map.of("error",exception.getMessage()));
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

Лабораторна ЛР11 реалізована в окремому пакеті та інтегрована у загальний застосунок.

Посилання на GitHub: https://github.com/hippo-lore/Java-Laboratory-Hub


# СР2. Проєкт другого модуля

Мета: об'єднати ЛР8–11 у єдиний вебзастосунок Java Laboratory Hub.
Реалізовано масиви, рядки, безпечні текстові і бінарні файли та JDBC CRUD у H2. PostgreSQL-конфігурація є бонусним профілем і не перевірена на сервері PostgreSQL.
Фактична перевірка проекту відбувається командами mvn clean test, mvn clean package і запуском JAR.
