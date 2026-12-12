package ua.nubip.kn24003p.lab7;

public class Car extends Vehicle implements Drivable, Serviceable {
    private int doors;
    private Engine engine;
    private String serviceStatus = "не перевірено";

    public Car() { this("Автомобіль", "Без бренду", 2026, 0.0, 5, new Engine()); }
    public Car(String name, String brand, int year, double speed, int doors, Engine engine) {
        super(name, brand, year, speed);
        this.doors = doors;
        this.engine = engine;
    }
    @Override public void showInfo() {
        System.out.printf("%s %s %d: %.1f км/год, дверей=%d%n", name, brand, year, speed, doors);
        engine.showInfo();
    }
    @Override public double getSpeed() { return speed; }
    @Override public void startEngine() { engine.start(); }
    @Override public void stopEngine() { engine.stop(); }
    @Override public void accelerate(double value) {
        if (!engine.isRunning()) throw new IllegalStateException("Двигун не запущено.");
        super.accelerate(value);
    }
    @Override public void brake() { speed = 0.0; }
    @Override public void inspect() { serviceStatus = "перевірено"; }
    @Override public void repair() { serviceStatus = "відремонтовано"; }
    @Override public String getServiceStatus() { return serviceStatus; }
    public Engine getEngine() { return engine; }
    public int getDoors() { return doors; }
}
