package actividad02;

import java.util.Scanner;

public class semana04x_02 {

    public static boolean divisible(int numero1, int numero2) {

        if (numero1 == 0 || numero2 == 0) {
            return false;
        }

        return numero1 % numero2 == 0 || numero2 % numero1 == 0;
    }

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.print("Ingrese el primer numero: ");
        int numero1 = teclado.nextInt();

        System.out.print("Ingrese el segundo numero: ");
        int numero2 = teclado.nextInt();

        boolean resultado = divisible(numero1, numero2);

        System.out.println("¿Uno divide al otro?: " + resultado);

        teclado.close();
    }
}