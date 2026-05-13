package chapter10oop.shapes;

public class Triangle extends Shape {

    double baza;
    double inaltime;

    public Triangle(double baza, double inaltime) {
        this.baza = baza;
        this.inaltime = inaltime;
    }

    @Override
    public double aria() {
        return baza * inaltime / 2;
    }
}