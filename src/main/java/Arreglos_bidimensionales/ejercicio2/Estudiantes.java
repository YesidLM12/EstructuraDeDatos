package Arreglos_bidimensionales.ejercicio2;

import java.util.Scanner;

public class Estudiantes {
    Scanner sc = new Scanner(System.in);
    double promedio;
    String[] estudiantesGanaron = new String[5];
    String[] estudiantesPerdieron = new String[5];

    public void llenarVector(String[] v) {
        for (int i = 0; i < v.length; i++) {
            System.out.println("Ingrese el nombre del estudiante: ");
            String nombre = sc.nextLine();

            // Validación
            if (nombre.length() < 3) System.out.println("nombre no válido");
            v[i] = nombre;
        }
    }

    public void llenarMatriz(double[][] m, String[] v) {
        for (int i = 0; i < m.length; i++) {
            System.out.println("notas de: " + v[i]);

            for (int j = 0; j < m[i].length; j++) {
                System.out.println("Ingrese la nota: ");
                double nota = sc.nextDouble();

                if (nota > 0 && nota <= 5)
                    m[i][j] = nota;
            }
            System.out.println("");
        }
        System.out.println("Se han registrado las notas!\n");
    }

    public void mostrarDatos(double[][] m, String[] v) {
        for (String n : v) {
            System.out.print(n + " ");
        }

        System.out.println();

        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                System.out.print(m[i][j] + ", ");
            }
            System.out.println("");
        }
    }

    public void calcularPromedio(double[][] m, String[] v) {
        for (int i = 0; i < m.length; i++) {
            double suma = 0;
            for (int j = 0; j < m[i].length; j++) {
                suma += m[i][j];
            }

            double promedio = suma / m[i].length;
            System.out.println(v[i] + "- promedio: " + promedio);
        }
    }

    public void ganaOPierde(double[][] m, String[] v) {

        for (int i = 0; i < m.length; i++) {
            double suma = 0;
            for (int j = 0; j < m[i].length; j++) {
                suma += m[i][j];
            }

            promedio = suma / m[i].length;
            if (promedio >= 3) {
                estudiantesGanaron[i] = v[i];

                System.out.println("Estudiantes que ganaron: ");
                for (String n : estudiantesGanaron) {
                    System.out.println("- " + n);
                }

            } else if (promedio < 3) {
                estudiantesPerdieron[i] = v[i];

                System.out.println("Estudiantes que perdieron: ");
                for (String n : estudiantesPerdieron) {
                    System.out.println("- " + n);
                }
            }
        }
    }
}
