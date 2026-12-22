package Actividad03;

import java.util.Scanner;

public class Ejercicio06 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.print("Ingrese el día: ");
        int dia = teclado.nextInt();

        System.out.print("Ingrese el mes: ");
        int mes = teclado.nextInt();

        System.out.print("Ingrese el año: ");
        int anio = teclado.nextInt();

        int anioCorto = anio % 100;

        System.out.println(dia + "/" + mes + "/" + anioCorto);

        teclado.close();
    }
}