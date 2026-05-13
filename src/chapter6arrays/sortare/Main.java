package chapter6arrays.sortare;

import java.util.Arrays;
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

        Arrays.sort(numere);

        for (int numar : numere) {
            System.out.print(numar + " ");
        }
    }
}