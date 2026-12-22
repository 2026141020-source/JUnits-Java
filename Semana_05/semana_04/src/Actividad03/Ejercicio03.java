package Actividad03;

import java.util.Scanner;

public class Ejercicio03 {

    public static double redondeo(double cantidad, int decimales) {

        double factor = Math.pow(10, decimales);

        return Math.round(cantidad * factor) / factor;
    }

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.print("Ingrese la cantidad: ");
        double cantidad = teclado.nextDouble();

        System.out.print("Ingrese el número de decimales: ");
        int decimales = teclado.nextInt();

        double resultado = redondeo(cantidad, decimales);

        System.out.println("Resultado: " + resultado);

        teclado.close();
    }
}