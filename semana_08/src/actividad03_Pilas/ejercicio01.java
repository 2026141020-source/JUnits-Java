package actividad03_Pilas;

import java.util.Stack;

public class ejercicio01 {

    public static void copiarPila(
            Stack<Integer> fuente,
            Stack<Integer> destino) {

        if (fuente == destino) {
            return;
        }

        Stack<Integer> auxiliar = new Stack<>();

        while (!destino.isEmpty()) {
            destino.pop();
        }

        while (!fuente.isEmpty()) {
            auxiliar.push(fuente.pop());
        }

        while (!auxiliar.isEmpty()) {
            int dato = auxiliar.pop();

            fuente.push(dato);
            destino.push(dato);
        }
    }

    public static void main(String[] args) {

        Stack<Integer> fuente = new Stack<>();
        Stack<Integer> destino = new Stack<>();

        fuente.push(10);
        fuente.push(20);
        fuente.push(30);

        copiarPila(fuente, destino);

        System.out.println("Fuente: " + fuente);
        System.out.println("Destino: " + destino);
    }
}