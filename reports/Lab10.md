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
