package Actividad03;

import java.util.Scanner;

public class actividad03x07 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        double compra, ganancia, venta;

        System.out.print("Ingrese el precio de compra: ");
        compra = teclado.nextDouble();

        ganancia = compra * 30 / 100;
        venta = compra + ganancia;

        System.out.println("La ganancia es: " + ganancia);
        System.out.println("El precio de venta es: " + venta);

        teclado.close();
    }
}