package ua.nubip.kn24003p.lab6;

public class Vehicle {
    protected String name;
    protected String brand;
    protected int year;
    protected double speed;

    public Vehicle() { this("Транспортний засіб", "Без бренду", 2026, 0.0); }
    public Vehicle(String name, String brand, int year, double speed) {
        this.name = name;
        this.brand = brand;
        this.year = year;
        this.speed = Math.max(0.0, speed);
    }
    public void showInfo() {
        System.out.printf("%s %s %d: швидкість %.1f км/год%n", name, brand, year, speed);
    }
    public void accelerate() { accelerate(10.0); }
    public void accelerate(double value) {
        if (value < 0) throw new IllegalArgumentException("Прискорення не може бути від'ємним.");
        speed += value;
    }
    public void brake() { speed = 0.0; }
    public double getSpeed() { return speed; }
    public String getName() { return name; }
    public String getBrand() { return brand; }
    public int getYear() { return year; }
}
