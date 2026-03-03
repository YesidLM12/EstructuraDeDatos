package Arreglos_Unidimensionales.vectores;

import java.util.Scanner;

public class MetodosOrdenacion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int opcion;
        boolean salir = false;
        int[] numeros = {15, 7, 9, 6, 2, 11, 24, 17, 3};

        do {
            System.out.println("1. Burbuja");
            System.out.println("2. Inserción");
            System.out.println("3. Selección");
            System.out.println("4. Mostrar vector");
            System.out.println("5. Salir");
            System.out.println("Ingrese su opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    burbuja(numeros);
                    break;
                case 2:
                    insercion(numeros);
                    break;
                case 3:
                    seleccion(numeros);
                    break;
                case 4:
                    mostrarVector(numeros);
                    break;
                case 5:
                    salir = true;
                    break;
                default:
                    System.out.println("Opción no válida");
                    break;
            }
        } while (!salir);
    }

    private static void mostrarVector(int[] vector) {
        for (int n : vector) {
            System.out.print(n + " | ");
        }
        System.out.println("\n");
    }

    public static void burbuja(int[] vector) {
        int mayor = vector[0];

        for (int i = 1; i < vector.length; i++) {
            for (int j = 0; j < vector.length - 1; j++) {
                if (vector[j] > vector[j + 1]) {
                    mayor = vector[j];
                    vector[j] = vector[j + 1];
                    vector[j + 1] = mayor;
                }
            }
        }

        System.out.println("Elementos ordenados!\n");
    }

    public static void insercion(int[] vector) {
        for (int i = 0; i < vector.length; i++) {
            int auxiliar = vector[i];
            int indice = i - 1;

            while (indice >= 0 && vector[indice] > auxiliar) {
                vector[indice + 1] = vector[indice];
                indice--;
            }

            vector[indice + 1] = auxiliar;
        }

        System.out.println("Elementos ordenados!\n");
    }

    public static void seleccion(int[] vector) {
        int min;
        int auxiliar;

        for (int i = 0; i < vector.length - 1; i++) {
            min = i;

            for (int j = i + 1; j < vector.length; j++) {
                if (vector[j] < vector[min]) {
                    min = j;
                }
            }

            auxiliar = vector[min];
            vector[min] = vector[i];
            vector[i] = auxiliar;
        }

        System.out.println("Elementos ordenados!\n");
    }
}
