package actividad05;

import java.util.Scanner;

public class actividad05x11 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        double kilos;
        double precioKilo;
        double total;
        double descuento;
        double pago;
        double ingresoTienda = 0;

        for (int i = 1; i <= 15; i++) {

            System.out.println("\nCliente " + i);

            System.out.print("Ingrese la cantidad de kilos: ");
            kilos = teclado.nextDouble();

            System.out.print("Ingrese el precio por kilo: ");
            precioKilo = teclado.nextDouble();

            total = kilos * precioKilo;

            if (kilos > 10) {
                descuento = total * 0.15;
            } else {
                descuento = 0;
            }

            pago = total - descuento;

            ingresoTienda = ingresoTienda + pago;

            System.out.println("El cliente debe pagar: $" + pago);
        }

        System.out.println("\n==============================");
        System.out.println("La tienda percibira: $" + ingresoTienda);
        System.out.println("==============================");

        teclado.close();
    }
}