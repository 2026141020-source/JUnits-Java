package Actividad03_Colas;

import java.util.Random;
import java.util.Scanner;

public class ejercicio01 {

    static class ColaCircular {

        private int[] datos;
        private int frente;
        private int fin;
        private int cantidad;

        public ColaCircular(int capacidad) {
            datos = new int[capacidad];
            frente = 0;
            fin = 0;
            cantidad = 0;
        }

        public boolean estaVacia() {
            return cantidad == 0;
        }

        public boolean estaLlena() {
            return cantidad == datos.length;
        }

        public void encolar(int numero) {

            if (estaLlena()) {
                throw new IllegalStateException("La cola está llena.");
            }

            datos[fin] = numero;
            fin = (fin + 1) % datos.length;
            cantidad++;
        }

        public int desencolar() {

            if (estaVacia()) {
                throw new IllegalStateException("La cola está vacía.");
            }

            int numero = datos[frente];
            frente = (frente + 1) % datos.length;
            cantidad--;

            return numero;
        }

        public int tamanio() {
            return cantidad;
        }

        public void mostrar() {

            System.out.print("[");

            for (int i = 0; i < cantidad; i++) {

                int posicion = (frente + i) % datos.length;

                System.out.print(datos[posicion]);

                if (i < cantidad - 1) {
                    System.out.print(", ");
                }
            }

            System.out.println("]");
        }
    }

    public static ColaCircular obtenerNegativos(
            ColaCircular original) {

        int cantidad = original.tamanio();

        ColaCircular negativos = new ColaCircular(
                Math.max(1, cantidad));

        for (int i = 0; i < cantidad; i++) {

            int numero = original.desencolar();

            if (numero < 0) {
                negativos.encolar(numero);
            }

            original.encolar(numero);
        }

        return negativos;
    }

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        Random aleatorio = new Random();

        ColaCircular original = new ColaCircular(100);

        for (int i = 0; i < 100; i++) {
            original.encolar(aleatorio.nextInt(51) - 25);
        }

        System.out.println("Cola original:");
        original.mostrar();

        System.out.print("¿Desea crear la cola de negativos? (S/N): ");
        String respuesta = teclado.nextLine();

        if (respuesta.equalsIgnoreCase("S")) {

            ColaCircular negativos = obtenerNegativos(original);

            System.out.println("Cola de números negativos:");
            negativos.mostrar();

            System.out.println("Cantidad de negativos: "
                    + negativos.tamanio());
        }

        teclado.close();
    }
}