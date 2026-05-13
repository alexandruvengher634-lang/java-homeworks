package chapter8methods.restaurant;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        RestaurantSystem r = new RestaurantSystem();

        r.afiseazaMeniu();

        System.out.print("Produs: ");
        int produs = input.nextInt() - 1;

        System.out.print("Cantitate: ");
        int cantitate = input.nextInt();

        double total = r.calculeazaTotal(produs, cantitate);

        System.out.println("Total: " + total);
    }
}