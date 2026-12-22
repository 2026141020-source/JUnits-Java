package actividad07;

import java.util.Scanner;

public class actividad04x10{

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        double precio;
        double totalCliente;
        double totalDia = 0;

        String otroArticulo = "S";
        String otroCliente = "S";

        while (otroCliente.equalsIgnoreCase("S")) {

            totalCliente = 0;
            otroArticulo = "S";

            while (otroArticulo.equalsIgnoreCase("S")) {

                System.out.print("Ingrese precio del articulo: ");
                precio = teclado.nextDouble();

                totalCliente = totalCliente + precio;

                System.out.print("¿Hay otro articulo? S/N: ");
                otroArticulo = teclado.next();
            }

            System.out.println("Total a pagar por el cliente: "
                    + totalCliente);

            totalDia = totalDia + totalCliente;

            System.out.print("¿Hay otro cliente? S/N: ");
            otroCliente = teclado.next();
        }

        System.out.println("\n==============================");
        System.out.println("RESULTADO FINAL");
        System.out.println("==============================");
        System.out.println("Total cobrado durante el dia: "
                + totalDia);

        teclado.close();
    }
}