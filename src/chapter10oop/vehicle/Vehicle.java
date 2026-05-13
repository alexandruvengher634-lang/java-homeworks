package chapter10oop.vehicle;

public class Vehicle {

    private String numar;
    private double consum;

    public Vehicle(String numar, double consum) {
        this.numar = numar;
        this.consum = consum;
    }

    public String getNumar() {
        return numar;
    }

    public double getConsum() {
        return consum;
    }
}