package actividad05;

import java.util.Scanner;

public class actividad05x05 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        double kilos;
        double precioKilo;
        double totalCompra;
        double porcentaje;
        double descuento;
        double totalPagar;

        System.out.print("Ingrese la cantidad de kilos de manzanas: ");
        kilos = teclado.nextDouble();

        System.out.print("Ingrese el precio por kilo: ");
        precioKilo = teclado.nextDouble();

        totalCompra = kilos * precioKilo;

        if (kilos <= 2) {
            porcentaje = 0;
        } else {
            if (kilos <= 5) {
                porcentaje = 0.10;
            } else {
                if (kilos <= 10) {
                    porcentaje = 0.15;
                } else {
                    porcentaje = 0.20;
                }
            }
        }

        descuento = totalCompra * porcentaje;

        totalPagar = totalCompra - descuento;

        System.out.println("Total de la compra: $" + totalCompra);
        System.out.println("Descuento: $" + descuento);
        System.out.println("Total a pagar: $" + totalPagar);

        teclado.close();
    }
}