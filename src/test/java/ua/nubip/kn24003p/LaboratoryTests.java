package ua.nubip.kn24003p;

import org.junit.jupiter.api.Test;
import ua.nubip.kn24003p.lab1.Lab1;
import ua.nubip.kn24003p.lab2.Lab2;
import ua.nubip.kn24003p.lab3.Lab3;
import ua.nubip.kn24003p.lab4.Lab4For;
import ua.nubip.kn24003p.lab4.Lab4While;
import ua.nubip.kn24003p.lab5.model.Expression;
import ua.nubip.kn24003p.lab6.Car;
import ua.nubip.kn24003p.lab6.Engine;
import ua.nubip.kn24003p.lab6.Vehicle;
import ua.nubip.kn24003p.lab7.Drivable;
import ua.nubip.kn24003p.lab7.Serviceable;

import static org.junit.jupiter.api.Assertions.*;

class LaboratoryTests {
    @Test void lab1FormulaAndCotangent() {
        double c = 1.0, x = 2.0;
        double expected = Math.pow(Math.cos(c)/Math.sin(c), 2)
            + (2*Math.pow(x,3)+5)/Math.sqrt(c+7);
        assertEquals(expected, Lab1.calculate(x,c), 1e-12);
    }
    @Test void lab2DomainAndTolerance() {
        assertNull(Lab2.validate(1,1));
        assertNotNull(Lab2.validate(1,-7));
        assertNotNull(Lab2.validate(Double.NaN,1));
        assertNotNull(Lab2.validate(1,Math.PI));
        assertThrows(IllegalArgumentException.class, () -> Lab2.calculate(1,-7));
    }
    @Test void lab3InputExceptions() {
        assertThrows(IllegalArgumentException.class, () -> Lab3.calculate("", "1"));
        assertThrows(NumberFormatException.class, () -> Lab3.calculate("abc", "1"));
        assertThrows(IllegalArgumentException.class, () -> Lab3.calculate("NaN", "1"));
        assertThrows(IllegalArgumentException.class, () -> Lab3.calculate("1", "-7"));
        assertTrue(Double.isFinite(Lab3.calculate("2", "1")));
    }
    @Test void lab4LoopCountAndEquality() {
        assertEquals(38, Lab4For.ITERATIONS);
        var forRows = Lab4For.calculate(1);
        var whileRows = Lab4While.calculate(1);
        assertEquals(38, forRows.size());
        assertEquals(38, whileRows.size());
        assertEquals(forRows.size(), whileRows.size());
        for (int i=0;i<38;i++) assertEquals(forRows.get(i).x(), whileRows.get(i).x(), 1e-12);
        assertEquals(-15, forRows.get(0).x(), 1e-12);
        assertEquals(7.2, forRows.get(37).x(), 1e-12);
    }
    @Test void lab4DomainCreatesSkippedRows() {
        var rows = Lab4For.calculate(-7);
        assertEquals(38, rows.size());
        assertTrue(rows.stream().allMatch(r -> r.status().startsWith("ПРОПУСК")));
    }
    @Test void lab5ConstructorsGettersSettersStatic() {
        int before = Expression.getObjectCount();
        Expression a = new Expression();
        Expression b = new Expression(2,1);
        assertEquals(0,a.getX()); assertEquals(1,a.getC());
        a.setX(-3); a.setC(1.5);
        assertEquals(-3,a.getX()); assertEquals(1.5,a.getC());
        assertEquals(before+2,Expression.getObjectCount());
        assertTrue(Double.isFinite(a.calculate()));
        assertTrue(Double.isFinite(Expression.calculate(2,1)));
        assertThrows(IllegalArgumentException.class, () -> a.setX(Double.NaN));
    }
    @Test void lab6InheritanceAggregationOverloadAndSpeed() {
        Engine engine = new Engine("Petrol",100,1.6);
        Car car = new Car("Авто","Test",2026,0,5,engine);
        assertInstanceOf(Vehicle.class,car);
        assertSame(engine,car.getEngine());
        assertThrows(IllegalStateException.class, () -> car.accelerate(10));
        car.startEngine(); car.accelerate(10); car.accelerate();
        assertEquals(20,car.getSpeed(),1e-12);
        car.brake(); assertEquals(0,car.getSpeed());
    }
    @Test void lab7AbstractionInterfacesAndPolymorphism() {
        ua.nubip.kn24003p.lab7.Engine engine =
            new ua.nubip.kn24003p.lab7.Engine("Hybrid",180,1.8);
        ua.nubip.kn24003p.lab7.Car car =
            new ua.nubip.kn24003p.lab7.Car("Седан","Toyota",2025,0,4,engine);
        ua.nubip.kn24003p.lab7.Vehicle vehicle = car;
        Drivable drivable = car;
        Serviceable serviceable = car;
        drivable.startEngine(); drivable.accelerate(15);
        assertEquals(15,vehicle.getSpeed(),1e-12);
        serviceable.inspect(); assertEquals("перевірено",serviceable.getServiceStatus());
        drivable.brake(); assertEquals(0,vehicle.getSpeed());
    }
}
