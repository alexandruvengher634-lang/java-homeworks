package chapter10oop.vehicle;

public class Main {
    public static void main(String[] args) {

        Car c = new Car("MD123", 7, 200);
        Truck t = new Truck("MD999", 20, 300, 5);

        System.out.println(c.calculeazaConsum());
        System.out.println(t.calculeazaConsum());
    }
}