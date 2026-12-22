package actividad02;

import java.util.Scanner;

public class Ejercicio4_7 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        double longitud;
        double anchura;
        double superficie;

        System.out.print("Ingrese la longitud: ");
        longitud = teclado.nextDouble();

        System.out.print("Ingrese la anchura: ");
        anchura = teclado.nextDouble();

        superficie = longitud * anchura;

        System.out.println("La superficie de la habitación es: " + superficie);
        teclado.close();
    }
}