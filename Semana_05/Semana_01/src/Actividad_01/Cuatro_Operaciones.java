package Actividad_01;

import java.util.Scanner;

public class Cuatro_Operaciones {
	
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        double A, B;
        double S, R, M, D;

        System.out.print("Ingrese el primer numero: ");
        A = entrada.nextDouble();

        System.out.print("Ingrese el segundo numero: ");
        B = entrada.nextDouble();

        S = A + B;
        R = A - B;
        M = A * B;
        D = A / B;

        System.out.println("Suma: " + S);
        System.out.println("Resta: " + R);
        System.out.println("Multiplicacion: " + M);
        System.out.println("Division: " + D);

        entrada.close();
    }
}