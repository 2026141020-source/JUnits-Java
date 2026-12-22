package actividad06;

import java.util.Scanner;

public class actividad06x05 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        double precio;
        double subtotal;
        double total = 0;

        int cantidad;

        String continuar = "S";

        while (continuar.equalsIgnoreCase("S")) {

            System.out.print("Ingrese el precio del articulo: ");
            precio = teclado.nextDouble();

            System.out.print("Ingrese la cantidad de articulos: ");
            cantidad = teclado.nextInt();

            subtotal = precio * cantidad;

            total = total + subtotal;

            System.out.println("Subtotal del articulo: " + subtotal);

            System.out.print("¿Desea agregar otro articulo? S/N: ");
            continuar = teclado.next();
        }

        System.out.println("\n==============================");
        System.out.println("TOTAL DE LA COMPRA: " + total);
        System.out.println("==============================");

        teclado.close();
    }
}