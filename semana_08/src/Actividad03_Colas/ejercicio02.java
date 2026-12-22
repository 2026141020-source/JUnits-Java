package Actividad03_Colas;


import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Objects;

public class ejercicio02 {

    public static <T> boolean sonIdenticas(
            Queue<T> cola1, Queue<T> cola2) {

        if (cola1.size() != cola2.size()) {
            return false;
        }

        Queue<T> copia1 = new LinkedList<>(cola1);
        Queue<T> copia2 = new LinkedList<>(cola2);

        while (!copia1.isEmpty()) {

            if (!Objects.equals(copia1.poll(), copia2.poll())) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        Queue<Integer> cola1 = new LinkedList<>();
        Queue<Integer> cola2 = new LinkedList<>();

        System.out.print("Cantidad de elementos de la primera cola: ");
        int cantidad1 = teclado.nextInt();

        for (int i = 0; i < cantidad1; i++) {
            System.out.print("Ingrese el elemento " + (i + 1) + ": ");
            cola1.offer(teclado.nextInt());
        }

        System.out.print("Cantidad de elementos de la segunda cola: ");
        int cantidad2 = teclado.nextInt();

        for (int i = 0; i < cantidad2; i++) {
            System.out.print("Ingrese el elemento " + (i + 1) + ": ");
            cola2.offer(teclado.nextInt());
        }

        System.out.println("Primera cola: " + cola1);
        System.out.println("Segunda cola: " + cola2);

        if (sonIdenticas(cola1, cola2)) {
            System.out.println("Las dos colas son idénticas.");
        } else {
            System.out.println("Las dos colas no son idénticas.");
        }

        teclado.close();
    }
}