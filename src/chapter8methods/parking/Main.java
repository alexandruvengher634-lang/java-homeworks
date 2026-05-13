package chapter8methods.parking;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        ParkingGarage p = new ParkingGarage();

        double total = 0;

        for (int i = 1; i <= 3; i++) {

            System.out.print("Ore masina " + i + ": ");
            double ore = input.nextDouble();

            double taxa = p.calculateCharges(ore);

            total += taxa;

            System.out.println("Taxa: " + taxa);
        }

        System.out.println("Total: " + total);
    }
}