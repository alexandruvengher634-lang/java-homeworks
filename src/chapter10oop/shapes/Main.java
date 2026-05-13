package chapter10oop.shapes;

public class Main {
    public static void main(String[] args) {

        Circle c = new Circle(5);
        Rectangle r = new Rectangle(4, 6);
        Triangle t = new Triangle(8, 3);

        System.out.println(c.aria());
        System.out.println(r.aria());
        System.out.println(t.aria());
    }
}