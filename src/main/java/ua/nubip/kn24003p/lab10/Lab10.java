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
