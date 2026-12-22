package Actividad_01;

import java.util.Scanner;

public class mayor_menor_igual {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        double A, B;

        System.out.print("Ingrese el primer numero: ");
        A = entrada.nextDouble();

        System.out.print("Ingrese el segundo numero: ");
        B = entrada.nextDouble();

        if (A > B) {
            System.out.println("El primer numero es MAYOR que el segundo");
        } else {
            if (A < B) {
                System.out.println("El primer numero es MENOR que el segundo");
            } else {
                System.out.println("Los dos numeros son IGUALES");
            }
        }

        entrada.close();
    }
}