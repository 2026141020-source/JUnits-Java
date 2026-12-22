package actividad07;

import java.util.Scanner;

public class actividad07x08 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int n;
        int contador;
        double numero;
        double menor;

        System.out.print("Ingrese cantidad de numeros: ");
        n = teclado.nextInt();

        System.out.print("Ingrese el primer numero: ");
        numero = teclado.nextDouble();

        menor = numero;
        contador = 2;

        while (contador <= n) {

            System.out.print("Ingrese el numero " + contador + ": ");
            numero = teclado.nextDouble();

            if (numero < menor) {

                menor = numero;
            }

            contador++;
        }

        System.out.println("\n==============================");
        System.out.println("RESULTADO");
        System.out.println("==============================");
        System.out.println("El menor valor es: " + menor);

        teclado.close();
    }
}