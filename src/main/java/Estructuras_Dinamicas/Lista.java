package Estructuras_Dinamicas;

public class Lista {
    // Establecer el nodo cabeza
    private Nodo CAB;

    public Lista() {
        CAB = null;
    }

    // validar lista vacía
    public boolean isEmpty() {
        return CAB == null;
    }

    // Insertar al inicio
    public void insertarComienzo(int dato) {
        // Crear el nuevo nodo
        Nodo nuevoNodo = new Nodo();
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
        Nodo nuevoNodo = new Nodo();
        nuevoNodo.info = dato;

        if (isEmpty()) {
            // Si la lista está vacía
            CAB = nuevoNodo;
            nuevoNodo.sig = null;
        } else {
            // Recorrer toda la lista hasta el último nodo
            Nodo t = CAB;
            while (t.sig != null) {
                t = t.sig; // avanzar al siguiente nodo
            }
            t.sig = nuevoNodo;
            nuevoNodo.sig = null;
        }
        System.out.println("Se ha registrado el dato!");
    }

    public void mostrarLista() {
        Nodo t  = CAB;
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
}
