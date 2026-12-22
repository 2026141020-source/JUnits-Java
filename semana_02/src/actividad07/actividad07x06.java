package actividad07;

import java.util.Scanner;

public class actividad07x06 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        double dinero;
        double interes;
        int mes = 1;

        System.out.print("Ingrese la cantidad de dinero a invertir: ");
        dinero = teclado.nextDouble();

        while (mes <= 12) {

            interes = dinero * 0.02;

            dinero = dinero + interes;

            mes++;
        }

        System.out.println("\n==============================");
        System.out.println("RESULTADO");
        System.out.println("==============================");
        System.out.printf("Cantidad despues de un año: %.2f%n", dinero);

        teclado.close();
    }
}