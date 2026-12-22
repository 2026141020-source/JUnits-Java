package actividad02;

import java.util.Scanner;

public class semana04x_01 {

    public static char positivoNegativo(int numero) {

        if (numero > 0) {
            return 'P';
        } else {
            return 'N';
        }
    }

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.print("Ingrese un numero entero: ");
        int numero = teclado.nextInt();

        char resultado = positivoNegativo(numero);

        System.out.println("Resultado: " + resultado);

        teclado.close();
    }
}