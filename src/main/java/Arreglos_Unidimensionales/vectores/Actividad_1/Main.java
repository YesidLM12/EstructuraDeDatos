package Arreglos_Unidimensionales.vectores.Actividad_1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese la cantidad de visitantes: ");
        int cantidadVisitantes = sc.nextInt();
        sc.nextLine();

        String[] nombres = new String[cantidadVisitantes];
        Double[] ventas = new Double[cantidadVisitantes];

        // 1. Llenar los vectores
        for (int i = 0; i < cantidadVisitantes; i++) {
            System.out.println("Ingrese el nombre del visitante: ");
            String nombre = sc.nextLine();
            if (nombre.length() < 3) System.out.println("nombre no válido");
            nombres[i] = nombre;

            System.out.println("Ingrese el valor de la venta: ");
            double venta = sc.nextDouble();
            sc.nextLine();
            if (venta < 0 ) System.out.println("Valor no válido.");
            ventas[i] = venta;
        }

        //2. Mostrar la información de los vectores
        System.out.print("Nombres: ");
        for (String n : nombres) {
            System.out.print(n + " | ");
        }
        System.out.println("\n");

        System.out.print("Ventas: ");
        for (double v : ventas) {
            System.out.print(v + " | ");
        }
        System.out.println("\n");

        // 3. Calcular y mostrar el valor total de las ventas
        double suma = 0;
        for (double v : ventas) {
            suma += v;
        }

        System.out.println("El total de las ventas es de: $" + suma);
        String nombreVentaMenor = nombres[0];
        double ventaMenor = ventas[0];

        // 4. Identificar la venta menor
        for (int i = 0; i < cantidadVisitantes; i++) {
            if (ventas[i] < ventaMenor) {
                ventaMenor = ventas[i];
                nombreVentaMenor = nombres[i];
            }
        }

        System.out.println("VENTA MENOR: " +
                "\nNombre: " + nombreVentaMenor +
                "\nValor venta: $" + ventaMenor);

        // 5. Promedio
        double sumaPromedio = 0;
        for (double v : ventas) {
            sumaPromedio += v;
        }

        double promedioVentas = suma / ventas.length;
        System.out.println("Promedio de las ventas: $" + promedioVentas);
    }
}
