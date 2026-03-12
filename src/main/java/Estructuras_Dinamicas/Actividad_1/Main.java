package Estructuras_Dinamicas.Actividad_1;

import Estructuras_Dinamicas.Lista;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;
        boolean salir = false;

        Lista_activadad1 listaSimple = new Lista_activadad1();

        do {
            System.out.println("Salarios de Empleados");
            System.out.println("1. Insertar por el comienzo");
            System.out.println("2. Insertar por el final");
            System.out.println("3. Mostrar elementos");
            System.out.println("4. Mostrar cantidad de datos almacenados");
            System.out.println("5. Mostrar total nomina");
            System.out.println("6. Mostrar el mayor y el menor salario");
            System.out.println("7. Salir");
            System.out.println("Ingrese su opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.println("Ingrese el salario: ");
                    listaSimple.insertarComienzo(sc.nextInt());
                    break;
                case 2:
                    System.out.println("Ingrese el salario: ");
                    listaSimple.insertarFinal(sc.nextInt());
                    break;
                case 3:
                    System.out.println("Elementos almacenados: ");
                    listaSimple.mostrarLista();
                    break;
                case 4:
                    listaSimple.contarDatos();
                    break;
                case 5:
                    listaSimple.mostrarTotalNomina();
                    break;

                case 6:
                    listaSimple.mostrarMayorYMenos();
                    break;
                case 7:
                    salir = true;
                    break;

                default:
                    System.out.println("Opción no válida");
            }
        } while (!salir);
    }
}
