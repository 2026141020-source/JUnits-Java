package actividad02;

import java.util.Scanner;

public class E4_11 { 

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int numero1;
        int numero2;
        int mayor;

        System.out.print("Ingrese el primer número: ");
        numero1 = teclado.nextInt();

        System.out.print("Ingrese el segundo número: ");
        numero2 = teclado.nextInt();

        mayor = (numero1 > numero2) ? numero1 : numero2;

        System.out.println("El mayor es: " + mayor);
        teclado.close();
    }
}