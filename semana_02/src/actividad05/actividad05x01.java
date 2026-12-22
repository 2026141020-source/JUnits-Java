package actividad05;

import java.util.Scanner;

public class actividad05x01 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int cantidad;
        double totalCompra;
        double descuento;
        double totalPagar;

        System.out.print("Ingrese la cantidad de computadoras: ");
        cantidad = teclado.nextInt();

        totalCompra = cantidad * 11000;

        if (cantidad < 5) {

            descuento = totalCompra * 0.10;

        } else {

            if (cantidad < 10) {

                descuento = totalCompra * 0.20;

            } else {

                descuento = totalCompra * 0.40;
            }
        }

        totalPagar = totalCompra - descuento;

        System.out.println("Total de la compra: $" + totalCompra);
        System.out.println("Descuento: $" + descuento);
        System.out.println("Total a pagar: $" + totalPagar);

        teclado.close();
    }
}