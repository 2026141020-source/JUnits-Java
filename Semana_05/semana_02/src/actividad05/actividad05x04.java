package actividad05;
import java.util.Scanner;

public class actividad05x04{

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        double precio;
        double descuento;
        double subtotal;
        double iva;
        double total;
        String marca;

        System.out.print("Ingrese el precio del estereo: ");
        precio = teclado.nextDouble();

        teclado.nextLine();

        System.out.print("Ingrese la marca: ");
        marca = teclado.nextLine();

        descuento = 0;

        if (precio >= 2000) {
            descuento = descuento + precio * 0.10;
        }

        if (marca.equalsIgnoreCase("NOSY")) {
            descuento = descuento + precio * 0.05;
        }

        subtotal = precio - descuento;

        iva = subtotal * 0.16;

        total = subtotal + iva;

        System.out.println("Descuento: $" + descuento);
        System.out.println("Subtotal: $" + subtotal);
        System.out.println("IVA: $" + iva);
        System.out.println("Total a pagar: $" + total);

        teclado.close();
    }
}