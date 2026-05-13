package chapter10oop.vehicle;

public class Truck extends Vehicle {

    double kilometri;
    double greutate;

    public Truck(String numar, double consum, double kilometri, double greutate) {
        super(numar, consum);
        this.kilometri = kilometri;
        this.greutate = greutate;
    }

    public double calculeazaConsum() {
        return getConsum() * kilometri / 100 + greutate * 0.2;
    }
}