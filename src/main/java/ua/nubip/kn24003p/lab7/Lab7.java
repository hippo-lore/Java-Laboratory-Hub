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
