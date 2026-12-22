package actividad02;

import java.util.Scanner;

public class Ejercicio4_10 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int mes;

        System.out.print("Ingrese el número del mes (1-12): ");
        mes = teclado.nextInt();

        switch (mes) {

            case 1:
                System.out.println("El mes tiene 31 días.");
                break;

            case 2:
                System.out.println("El mes tiene 28 días.");
                break;

            case 3:
                System.out.println("El mes tiene 31 días.");
                break;

            case 4:
                System.out.println("El mes tiene 30 días.");
                break;

            case 5:
                System.out.println("El mes tiene 31 días.");
                break;

            case 6:
                System.out.println("El mes tiene 30 días.");
                break;

            case 7:
                System.out.println("El mes tiene 31 días.");
                break;

            case 8:
                System.out.println("El mes tiene 31 días.");
                break;

            case 9:
                System.out.println("El mes tiene 30 días.");
                break;

            case 10:
                System.out.println("El mes tiene 31 días.");
                break;

            case 11:
                System.out.println("El mes tiene 30 días.");
                break;

            case 12:
                System.out.println("El mes tiene 31 días.");
                break;

            default:
                System.out.println("Número de mes inválido.");
                teclado.close();
        }
    }
}
