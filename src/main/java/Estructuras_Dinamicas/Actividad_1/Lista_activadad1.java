package Estructuras_Dinamicas.Actividad_1;

public class Lista_activadad1 {
    // Establecer el nodo cabeza
    private Nodo_actividad1 CAB;

    public Lista_activadad1() {
        CAB = null;
    }

    // validar lista vacía
    public boolean isEmpty() {
        return CAB == null;
    }

    // Insertar al inicio
    public void insertarComienzo(int dato) {
        // Crear el nuevo nodo
        Nodo_actividad1 nuevoNodo = new Nodo_actividad1();
        // Almacenar el dato en el nodo
        nuevoNodo.info = dato;
        // Enlazar los nodos
        if (isEmpty()) {
            // Si la lista está vacía
            CAB = nuevoNodo;
            nuevoNodo.sig = null;
        } else {
            nuevoNodo.sig = CAB;
            CAB = nuevoNodo;
        }

        System.out.println("Se ha registrado el dato!");
    }

    //Insertar por el final
    public void insertarFinal(int dato) {
        Nodo_actividad1 nuevoNodo = new Nodo_actividad1();
        nuevoNodo.info = dato;

        if (isEmpty()) {
            // Si la lista está vacía
            CAB = nuevoNodo;
            nuevoNodo.sig = null;
        } else {
            // Recorrer toda la lista hasta el último nodo
            Nodo_actividad1 t = CAB;
            while (t.sig != null) {
                t = t.sig; // avanzar al siguiente nodo
            }
            t.sig = nuevoNodo;
            nuevoNodo.sig = null;
        }
        System.out.println("Se ha registrado el dato!");
    }

    public void mostrarLista() {
        Nodo_actividad1 t = CAB;
        if (!isEmpty()) {
            while (t != null) {
                System.out.print(t.info + "-> ");
                t = t.sig;
            }
            System.out.println("");
        } else {
            System.out.println("Lista vacía! \n");
        }
    }

    public void mostrarTotalNomina() {
        double total = 0;
        Nodo_actividad1 actual = CAB;

        while (actual != null) {
            total += actual.info;
            actual = actual.sig;
        }

        System.out.println("El total de la nomina es: " + total);
    }

    public void contarDatos() {
        int contador = 0;
        Nodo_actividad1 actual = CAB;

        while (actual != null) {
            contador++;
            actual = actual.sig;
        }

        System.out.println("Cantidad de datos: " + contador);
    }

    public void mostrarMayorYMenos() {
        if (isEmpty()) {
            System.out.println("La lista está vacía");
            return;
        }

        Nodo_actividad1 actual = CAB;

        double mayor = actual.info;
        double menor = actual.info;

        while (actual != null) {
            if (actual.info < menor) {
                menor = actual.info;
            }

            if (actual.info > mayor) {
                mayor = actual.info;
            }

            actual = actual.sig;
        }

        System.out.println("El menor ingreso es: " + menor);
        System.out.println("El mayor ingreso es: " + mayor);
    }
}
