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
