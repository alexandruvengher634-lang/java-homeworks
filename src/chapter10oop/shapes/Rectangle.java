package chapter10oop.shapes;

public class Rectangle extends Shape {

    double lungime;
    double latime;

    public Rectangle(double lungime, double latime) {
        this.lungime = lungime;
        this.latime = latime;
    }

    @Override
    public double aria() {
        return lungime * latime;
    }
}