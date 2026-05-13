package chapter8methods.geometry;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Geometry g = new Geometry();

        System.out.print("Latura: ");
        double l = input.nextDouble();
        System.out.println(g.ariaPatrat(l));

        System.out.print("Lungime: ");
        double lungime = input.nextDouble();

        System.out.print("Latime: ");
        double latime = input.nextDouble();

        System.out.println(g.ariaDreptunghi(lungime, latime));

        System.out.print("Raza: ");
        double raza = input.nextDouble();

        System.out.println(g.ariaCerc(raza));
    }
}