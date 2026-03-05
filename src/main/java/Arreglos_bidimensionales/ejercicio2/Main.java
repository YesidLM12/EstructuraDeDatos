package Arreglos_bidimensionales.ejercicio2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Estudiantes estudiantes = new Estudiantes();
        double [][] notas = new double[5][4];
        String[] nombresEstudiantes = new String[5];
        boolean salir = false;

        do{
            System.out.println("1. Llenar vectores");
            System.out.println("2. Mostrar datos");
            System.out.println("3. Calcular promedio");
            System.out.println("4. Resultados");
            System.out.println("5.salir");
            int opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion){
                case 1:
                    estudiantes.llenarVector(nombresEstudiantes);
                    estudiantes.llenarMatriz(notas,nombresEstudiantes);
                    break;
                case 2:
                    estudiantes.mostrarDatos(notas, nombresEstudiantes);
                    break;
                case 3:
                    estudiantes.calcularPromedio(notas,nombresEstudiantes);
                    break;
                case 4:
                    estudiantes.ganaOPierde(notas,nombresEstudiantes);
                    break;
                case 5:
                    salir = true;
                    break;
                default:
                    System.out.println("Opción no válida.");
            }

        }while(!salir);
    }
}
