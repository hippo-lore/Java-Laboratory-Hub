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
