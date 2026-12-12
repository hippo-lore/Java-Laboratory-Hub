package ua.nubip.kn24003p.lab6;

public class Lab6 {
    public static void main(String[] args) {
        Engine engine = new Engine("Гібридний", 180.0, 1.8);
        Car car = new Car("Авто", "Toyota", 2025, 0.0, 5, engine);
        Vehicle reference = car;
        reference.showInfo();
        car.startEngine();
        car.accelerate(25.0);
        car.accelerate();
        car.brake();
        car.stopEngine();
        car.showInfo();
        new Car().showInfo();
        new Engine().showInfo();
    }
}
