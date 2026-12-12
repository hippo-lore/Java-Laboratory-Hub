package ua.nubip.kn24003p.lab5.model;

public class Expression {
    private double x;
    private double c;
    private static int objectCount;

    public Expression() {
        this(0.0, 1.0);
    }

    public Expression(double x, double c) {
        setX(x);
        setC(c);
        objectCount++;
    }

    public double getX() { return x; }
    public void setX(double x) {
        if (!Double.isFinite(x)) throw new IllegalArgumentException("x має бути скінченним.");
        this.x = x;
    }
    public double getC() { return c; }
    public void setC(double c) {
        if (!Double.isFinite(c)) throw new IllegalArgumentException("c має бути скінченним.");
        this.c = c;
    }
    public double calculate() { return calculate(x, c); }
    public static double calculate(double x, double c) {
        if (!Double.isFinite(x) || !Double.isFinite(c)) throw new IllegalArgumentException("Аргументи мають бути скінченними.");
        if (!(c > -7.0)) throw new IllegalArgumentException("Порушено ОДЗ: c > -7.");
        if (Math.abs(Math.sin(c)) <= 1e-12) throw new IllegalArgumentException("Порушено ОДЗ: sin(c) дорівнює нулю.");
        return Math.pow(Math.cos(c) / Math.sin(c), 2)
            + (2 * Math.pow(x, 3) + 5) / Math.sqrt(c + 7);
    }
    public static int getObjectCount() { return objectCount; }
}
