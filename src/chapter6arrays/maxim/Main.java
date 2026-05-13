package chapter6arrays.maxim;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Numar elemente: ");
        int n = input.nextInt();

        int[] numere = new int[n];

        for (int i = 0; i < n; i++) {
            numere[i] = input.nextInt();
        }

        int maxim = numere[0];
        int pozitie = 0;

        for (int i = 1; i < n; i++) {
            if (numere[i] > maxim) {
                maxim = numere[i];
                pozitie = i;
            }
        }

        System.out.println("Maxim: " + maxim);
        System.out.println("Pozitie: " + pozitie);
    }
}