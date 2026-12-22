package actividad03_Pilas;

import java.util.ArrayList;
import java.util.Scanner;

public class ejercicio06 {

    static class Nodo {

        char dato;
        Nodo siguiente;

        Nodo(char dato) {
            this.dato = dato;
        }
    }

    static class ListaCircular {

        Nodo ultimo;

        void agregarFinal(char dato) {

            Nodo nuevo = new Nodo(dato);

            if (ultimo == null) {
                nuevo.siguiente = nuevo;
            } else {
                nuevo.siguiente = ultimo.siguiente;
                ultimo.siguiente = nuevo;
            }

            ultimo = nuevo;
        }

        char quitarPrimero() {

            if (ultimo == null) {
                throw new IllegalStateException("Lista vacía.");
            }

            Nodo primero = ultimo.siguiente;

            if (primero == ultimo) {
                ultimo = null;
            } else {
                ultimo.siguiente = primero.siguiente;
            }

            return primero.dato;
        }
    }

    public static boolean esPalindromo(String frase) {

        ArrayList<Character> pila = new ArrayList<>();
        ListaCircular lista = new ListaCircular();

        for (int i = 0; i < frase.length(); i++) {

            char letra = frase.charAt(i);

            pila.add(letra);
            lista.agregarFinal(letra);
        }

        while (!pila.isEmpty()) {

            char desdeFinal = pila.remove(pila.size() - 1);
            char desdeInicio = lista.quitarPrimero();

            if (desdeFinal != desdeInicio) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        while (true) {

            System.out.print("Ingrese una frase (FIN para salir): ");
            String frase = teclado.nextLine();

            if (frase.equalsIgnoreCase("FIN")) {
                break;
            }

            if (esPalindromo(frase)) {
                System.out.println("La frase es palíndromo.");
            } else {
                System.out.println("La frase no es palíndromo.");
            }
        }

        teclado.close();
    }
}