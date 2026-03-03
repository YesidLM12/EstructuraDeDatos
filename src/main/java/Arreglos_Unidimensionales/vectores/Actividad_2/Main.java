package Arreglos_Unidimensionales.vectores.Actividad_2;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean salir = false;
        int opcion;

        System.out.println("Ingrese la cantidad de visitantes: ");
        int cantidadVisitantes = sc.nextInt();
        sc.nextLine();

        String [] pacientes = new String[cantidadVisitantes];
        int [] cantidadMuestras = new int[cantidadVisitantes];
        int [] edades = new int[cantidadVisitantes];

        do{
            System.out.println("1. Llenar vectores");
            System.out.println("2. Mostrar vectores (desordenados)");
            System.out.println("3. Ordenar valores");
            System.out.println("Ingrese su opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion){
                case 1:
                    LlenarVectores(pacientes,cantidadMuestras,edades);
                    System.out.println("Información registrada correctamente");
                    break;
                case 2:
                    getVectores(pacientes,cantidadMuestras,edades);
                    break;
                case 3:
                    seleccion(pacientes,cantidadMuestras,edades);
                    break;
            }
        }while(!salir);

    }

    public static void LlenarVectores(String[] pacientes, int[]cantidadMuestras, int[]edades) {
        Scanner sc = new Scanner(System.in);

        for (int i = 0; i < pacientes.length; i++) {
            System.out.println("Ingrese el nombre del visitante: ");
            String nombre = sc.nextLine();
            if (nombre.length() < 3) System.out.println("nombre no válido");
            pacientes[i] = nombre;

            System.out.println("Ingrese la cantidad de muestras: ");
            int muestras = sc.nextInt();
            sc.nextLine();
            if (muestras < 0 ) System.out.println("Valor no válido.");
            cantidadMuestras[i] = muestras;

            System.out.println("Ingresa la edad del paciente: ");
            int edad = sc.nextInt();
            sc.nextLine();
            edades[i] = edad;
        }
    }

    public static void getVectores(String[] pacientes, int[]cantidadMuestras, int[]edades){

        System.out.print("cantidad muestras: ");
        for (int v : cantidadMuestras) {
            System.out.print(v + " | ");
        }
        System.out.println();

        System.out.print("Pacientes: ");
        for(String v: pacientes) {
            System.out.print(v + " | " );
        }

        System.out.println();

        System.out.print("Edades: ");
        for (int v : edades){
            System.out.print(v + " | ");
        }

        System.out.println();
    }

    public static void seleccion(String[] pacientes, int[]cantidadMuestras, int[]edades) {
        int min;
        int auxiliar;
        int edad;
        String pacie;

        for (int i = 0; i < cantidadMuestras.length - 1; i++) {
            min = i;

            for (int j = i + 1; j < cantidadMuestras.length; j++) {
                if (cantidadMuestras[j] < cantidadMuestras[min]) {
                    min = j;
                }
            }

            auxiliar = cantidadMuestras[min];
            cantidadMuestras[min] = cantidadMuestras[i];
            cantidadMuestras[i] = auxiliar;

            edad = cantidadMuestras[min];
            cantidadMuestras[min] = cantidadMuestras[i];
            cantidadMuestras[i] = edad;

            pacie = String.valueOf(Integer.parseInt(pacientes[min]));
            pacientes[min] = pacientes[i];
            pacientes[i] = pacie;
        }

        System.out.println("Elementos ordenados!\n");
    }

    public void masMuestras(String[] pacientes, int[]cantidadMuestras){
        String nombrePaciente= pacientes[0];
        int Muestras =cantidadMuestras[0];

        for (int i = 0; i < cantidadMuestras.length; i++) {
            if (cantidadMuestras[i] < Muestras) {
                Muestras= cantidadMuestras[i];
                nombrePaciente = pacientes[i];
            }
        }

        System.out.println("Menor cantidad de muestras: \nNombre: " + nombrePaciente +
                "\nCantidad de muestras: " + Muestras);

        for (int i = 0; i > cantidadMuestras.length; i++) {
            if (cantidadMuestras[i] > Muestras) {
                Muestras= cantidadMuestras[i];
                nombrePaciente = pacientes[i];
            }
        }

        System.out.println("Mayor cantidad de muestras: \nNombre: " + nombrePaciente);
    }
}
