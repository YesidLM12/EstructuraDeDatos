package Estructuras_Dinamicas;

import java.util.Scanner;

public class EjemploListaSimple {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;
        boolean salir = false;

        Lista listaSimple = new Lista();

        do {
            System.out.println("1. Insertar por el comienzo");
            System.out.println("2. Insertar por el final");
            System.out.println("3. Mostrar elementos");
            System.out.println("4. Salir");
            System.out.println("Ingrese su opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.println("Ingrese el número: ");
                    listaSimple.insertarComienzo(sc.nextInt());
                    break;
                case 2:
                    System.out.println("Ingrese el número: ");
                    listaSimple.insertarFinal(sc.nextInt());
                    break;
                case 3:
                    System.out.println("Elementos almacenados: ");
                    listaSimple.mostrarLista();
                    break;
                case 4:
                    salir = true;
                    break;
                default:
                    System.out.println("Opción no válida");
            }
        } while (!salir);
    }
}
