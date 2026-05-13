package chapter6arrays.parimpare;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Numar elemente: ");
        int n = input.nextInt();

        int[] numere = new int[n];

        int pare = 0;
        int impare = 0;

        for (int i = 0; i < n; i++) {
            numere[i] = input.nextInt();

            if (numere[i] % 2 == 0) {
                pare++;
            } else {
                impare++;
            }
        }

        System.out.println("Pare: " + pare);
        System.out.println("Impare: " + impare);
    }
}