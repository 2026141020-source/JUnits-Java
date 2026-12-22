package Actividad03;

import java.util.Scanner;

public class actividad03x02 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        double numero;

        System.out.print("Ingrese un numero: ");
        numero = teclado.nextDouble();

        if (numero < 0) {
            numero = numero * -1;
        }

        System.out.println("Valor absoluto: " + numero);

        teclado.close();
    }
}