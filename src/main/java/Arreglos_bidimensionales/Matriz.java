package Arreglos_bidimensionales;

import java.util.Scanner;

public class Matriz {
    Scanner sc = new Scanner(System.in);

    private int sumaPrincipal = 0;
    private int sumaSecundaria = 0;

    public void llenarMatriz(int[][] m) {
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                System.out.println("Ingrese el número: ");
                m[i][j] = sc.nextInt();
            }
            System.out.println("");
        }
        System.out.println("Se han registrado los números!\n");
    }

    public void mostrarMatriz(int[][] m) {
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                System.out.print(m[i][j] + " ");
            }
            System.out.println("");
        }
    }

    public void sumaPrincipal(int[][] m) {
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                if (i == j) {
                    sumaPrincipal += m[i][j];
                }
            }
            System.out.println("");
        }
        System.out.println("Suma: " + sumaPrincipal);
    }

    public void sumaSecundaria(int[][] m) {
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                if (j == m.length - 1 - i) {
                    sumaSecundaria += m[i][j];
                }
            }
            System.out.println("");
        }
        System.out.println("Suma: " + sumaSecundaria);
    }
}
