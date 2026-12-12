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
