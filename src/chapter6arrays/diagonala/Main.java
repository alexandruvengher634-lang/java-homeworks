package chapter6arrays.diagonala;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Dimensiune: ");
        int n = input.nextInt();

        int[][] matrice = new int[n][n];

        int suma = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrice[i][j] = input.nextInt();

                if (i == j) {
                    suma += matrice[i][j];
                }
            }
        }

        System.out.println("Suma diagonalei: " + suma);
    }
}