package chapter6arrays.transpusa;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Linii: ");
        int linii = input.nextInt();

        System.out.print("Coloane: ");
        int coloane = input.nextInt();

        int[][] matrice = new int[linii][coloane];

        for (int i = 0; i < linii; i++) {
            for (int j = 0; j < coloane; j++) {
                matrice[i][j] = input.nextInt();
            }
        }

        for (int i = 0; i < coloane; i++) {
            for (int j = 0; j < linii; j++) {
                System.out.print(matrice[j][i] + " ");
            }
            System.out.println();
        }
    }
}