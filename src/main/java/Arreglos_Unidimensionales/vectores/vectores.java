package Arreglos_Unidimensionales.vectores;

import java.util.Scanner;

public class vectores {
    /*
     * Hacer un programa para almacenar las edades de un grupo
     * de 5 personas y determinar el promedio de edades y
     * mostrar la cantidad de mayores y menores de edad*/

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] edad = new int[5];
        int promedio = 0;
        int suma = 0;
        int cantidadMayores = 0;
        int cantidadMenores = 0;

        for (int i = 0; i < 5; i++) {
            System.out.println("Ingrese la edad: ");
            edad[i] = sc.nextInt();

            suma += edad[i];
            if (edad[i] < 18) cantidadMenores++;
            if (edad[i] >= 18) cantidadMayores++;
            if (edad[i] <= 0) System.out.println("Edad incorrecta");

        }

        for (int e : edad) {
            System.out.print(e + " | ");
        }
        System.out.println();

        promedio = suma / edad.length;

        System.out.println("Promedio de edad: " + promedio +
                "\nCantidad de menores de edad: " + cantidadMenores +
                "\nCantidad de Mayores de edad: " + cantidadMayores
        );
    }
}
