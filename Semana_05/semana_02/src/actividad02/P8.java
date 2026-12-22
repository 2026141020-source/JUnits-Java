package actividad02;

import java.util.Scanner;

public class P8 {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        double m1, m2, d;
        double fuerza;

        final double G = 6.673e-8;

        System.out.print("Ingrese la masa del primer cuerpo en gramos: ");
        m1 = entrada.nextDouble();

        System.out.print("Ingrese la masa del segundo cuerpo en gramos: ");
        m2 = entrada.nextDouble();

        System.out.print("Ingrese la distancia entre los cuerpos en centimetros: ");
        d = entrada.nextDouble();

        fuerza = G * (m1 * m2) / (d * d);

        System.out.println("Fuerza gravitacional: " + fuerza + " dinas");

        entrada.close();
    }
}