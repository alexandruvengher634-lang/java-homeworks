package chapter10oop.vehicle;

public class Car extends Vehicle {

    double kilometri;

    public Car(String numar, double consum, double kilometri) {
        super(numar, consum);
        this.kilometri = kilometri;
    }

    public double calculeazaConsum() {
        return getConsum() * kilometri / 100;
    }
}