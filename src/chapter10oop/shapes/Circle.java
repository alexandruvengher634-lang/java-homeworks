package chapter10oop.shapes;

public class Circle extends Shape {

    double raza;

    public Circle(double raza) {
        this.raza = raza;
    }

    @Override
    public double aria() {
        return 3.14 * raza * raza;
    }
}