package Actividad03;

import java.util.Scanner;

public class actividad03x10 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        double exm, m1, m2, m3, promm, mat;
        double exa, a1, a2, proma, alg;
        double exl, l1, l2, l3, proml, len;
        double general;

        // MATEMATICAS
        System.out.println("=== MATEMATICAS ===");

        System.out.print("Ingrese nota del examen: ");
        exm = teclado.nextDouble();

        System.out.print("Ingrese nota de la tarea 1: ");
        m1 = teclado.nextDouble();

        System.out.print("Ingrese nota de la tarea 2: ");
        m2 = teclado.nextDouble();

        System.out.print("Ingrese nota de la tarea 3: ");
        m3 = teclado.nextDouble();

        promm = (m1 + m2 + m3) / 3;

        mat = exm * 90 / 100 + promm * 10 / 100;

        // ALGORITMOS
        System.out.println("\n=== ALGORITMOS ===");

        System.out.print("Ingrese nota del examen: ");
        exa = teclado.nextDouble();

        System.out.print("Ingrese nota de la tarea 1: ");
        a1 = teclado.nextDouble();

        System.out.print("Ingrese nota de la tarea 2: ");
        a2 = teclado.nextDouble();

        proma = (a1 + a2) / 2;

        alg = exa * 80 / 100 + proma * 20 / 100;

        // LENGUAJE DE PROGRAMACION
        System.out.println("\n=== LENGUAJE DE PROGRAMACION ===");

        System.out.print("Ingrese nota del examen: ");
        exl = teclado.nextDouble();

        System.out.print("Ingrese nota de la tarea 1: ");
        l1 = teclado.nextDouble();

        System.out.print("Ingrese nota de la tarea 2: ");
        l2 = teclado.nextDouble();

        System.out.print("Ingrese nota de la tarea 3: ");
        l3 = teclado.nextDouble();

        proml = (l1 + l2 + l3) / 3;

        len = exl * 85 / 100 + proml * 15 / 100;

        // PROMEDIO GENERAL
        general = (mat + alg + len) / 3;

        System.out.println("\n=== RESULTADOS ===");
        System.out.println("Promedio de Matematicas: " + mat);
        System.out.println("Promedio de Algoritmos: " + alg);
        System.out.println("Promedio de Lenguaje: " + len);
        System.out.println("Promedio general: " + general);

        teclado.close();
    }
}
