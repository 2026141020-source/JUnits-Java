package actividad02;

import java.util.Scanner;

public class Ejercicio4_4 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int numero;
        int resultado;

        System.out.print("Ingrese un número entero: ");

        numero = teclado.nextInt();

        resultado = numero * 2;

        System.out.println("El resultado es: " + resultado);

        teclado.close();
    }
}