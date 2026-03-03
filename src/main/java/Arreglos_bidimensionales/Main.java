package Arreglos_bidimensionales;


public class Main {
    public static void main(String[] args) {
        int[][] mt = new int[3][3];
        Matriz m = new Matriz();
        m.llenarMatriz(mt);
        m.mostrarMatriz(mt);
        m.sumaPrincipal(mt);
        m.sumaSecundaria(mt);

    }


}
