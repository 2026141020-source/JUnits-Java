package actividad01;

import java.util.Scanner;

public class Ejercicio09 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        double lado;
        double area;
        double volumen;

        System.out.print("¿Lado del Cubo (en metros)? ");
        lado = teclado.nextDouble();

        area = 6 * lado * lado;
        volumen = lado * lado * lado;

        System.out.printf("Área del Cubo: %.3f metros cuadrados%n", area);
        System.out.printf("Volumen del Cubo: %.3f metros cúbicos%n", volumen);

        teclado.close();
    }
}