package actividad06;

import java.util.Scanner;

public class actividad06x04 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        double importe;
        double descuento;
        double totalPagar;

        String color;
        String continuar = "S";

        while (continuar.equalsIgnoreCase("S")) {

            System.out.print("Ingrese el importe de la compra: ");
            importe = teclado.nextDouble();

            System.out.println("Ingrese el color de la bolita:");
            System.out.println("R = Roja");
            System.out.println("A = Amarilla");
            System.out.println("B = Blanca");
            System.out.print("Color: ");
            color = teclado.next();

            if (color.equalsIgnoreCase("R")) {

                descuento = importe * 0.40;

            } else {

                if (color.equalsIgnoreCase("A")) {

                    descuento = importe * 0.25;

                } else {

                    descuento = 0;
                }
            }

            totalPagar = importe - descuento;

            System.out.println("\n--- RESULTADO ---");
            System.out.println("Importe de compra: " + importe);
            System.out.println("Descuento: " + descuento);
            System.out.println("Total a pagar: " + totalPagar);

            System.out.print("\n¿Desea procesar otro cliente? S/N: ");
            continuar = teclado.next();
        }

        teclado.close();
    }
}