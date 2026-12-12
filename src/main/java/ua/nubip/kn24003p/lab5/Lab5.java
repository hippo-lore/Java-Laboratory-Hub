package ua.nubip.kn24003p.lab5;

import ua.nubip.kn24003p.lab5.model.Expression;

public class Lab5 {
    public static void main(String[] args) {
        Expression first = new Expression();
        Expression second = new Expression(2.0, 1.0);
        first.setX(-3.0);
        first.setC(1.5);
        System.out.println("Об'єкт 1 getX: " + first.getX());
        System.out.println("Об'єкт 1 getC: " + first.getC());
        System.out.println("Нестатичний метод: " + first.calculate());
        System.out.println("Статичний метод: " + Expression.calculate(2.0, 1.0));
        System.out.println("Об'єкт 2: " + second.calculate());
        System.out.println("Кількість об'єктів: " + Expression.getObjectCount());
    }
}
