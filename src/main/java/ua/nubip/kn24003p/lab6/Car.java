package ua.nubip.kn24003p.lab6;

public class Car extends Vehicle {
    private int doors;
    private Engine engine;

    public Car() { this("Автомобіль", "Без бренду", 2026, 0.0, 5, new Engine()); }
    public Car(String name, String brand, int year, double speed, int doors, Engine engine) {
        super(name, brand, year, speed);
        this.doors = doors;
        this.engine = engine;
    }
    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println("Кількість дверей: " + doors);
        engine.showInfo();
    }
    public void startEngine() { engine.start(); }
    public void stopEngine() { engine.stop(); }
    @Override
    public void accelerate(double value) {
        if (!engine.isRunning()) throw new IllegalStateException("Двигун не запущено.");
        super.accelerate(value);
    }
    @Override
    public void brake() {
        super.brake();
    }
    public Engine getEngine() { return engine; }
    public int getDoors() { return doors; }
}
