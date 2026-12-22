package actividad05;

import java.util.Scanner;

public class actividad05x02 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int cantidad;
        double precio;
        double total;

        System.out.print("Ingrese la cantidad de llantas: ");
        cantidad = teclado.nextInt();

        if (cantidad < 5) {
            precio = 300;
        } else {
            if (cantidad <= 10) {
                precio = 250;
            } else {
                precio = 200;
            }
        }

        total = cantidad * precio;

        System.out.println("Precio por llanta: $" + precio);
        System.out.println("Total de la compra: $" + total);

        teclado.close();
    }
}