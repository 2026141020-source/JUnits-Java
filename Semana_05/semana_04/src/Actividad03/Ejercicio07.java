package Actividad03;

import java.util.Scanner;

public class Ejercicio07 {

    public static void convertirPolares(double r, double theta) {
        double x = r * Math.cos(theta);
        double y = r * Math.sin(theta);

        System.out.println("x = " + x);
        System.out.println("y = " + y);
    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        double r, theta;

        System.out.print("Ingrese el radio: ");
        r = teclado.nextDouble();

        System.out.print("Ingrese el angulo en radianes: ");
        theta = teclado.nextDouble();

        convertirPolares(r, theta);
        
        teclado.close();
    }
}