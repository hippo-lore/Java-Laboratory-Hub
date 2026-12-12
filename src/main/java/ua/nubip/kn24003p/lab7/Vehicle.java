package ua.nubip.kn24003p.lab7;

public abstract class Vehicle {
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
    public abstract void showInfo();
    public abstract double getSpeed();
    public void accelerate(double value) { if (value < 0) throw new IllegalArgumentException("Від'ємне прискорення."); speed += value; }
}
