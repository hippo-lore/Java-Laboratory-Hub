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
