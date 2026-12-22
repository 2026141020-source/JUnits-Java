package actividad04;
import java.util.Scanner;

public class actividad04x06 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        double ingresos;
        double costoCasa;
        double primerPago;
        double resto;
        double pagoMensual;

        System.out.print("Ingrese los ingresos del comprador: ");
        ingresos = teclado.nextDouble();

        System.out.print("Ingrese el costo de la casa: ");
        costoCasa = teclado.nextDouble();

        if (ingresos < 8000) {

            primerPago = costoCasa * 0.15;
            resto = costoCasa - primerPago;
            pagoMensual = resto / 120;

        } else {

            primerPago = costoCasa * 0.30;
            resto = costoCasa - primerPago;
            pagoMensual = resto / 84;
        }

        System.out.println("Primer pago: $" + primerPago);
        System.out.println("Pago mensual: $" + pagoMensual);

        teclado.close();
    }
}