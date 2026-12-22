package actividad04;
import java.util.Scanner;

public class actividad04x04 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        double monto;
        double cuota;

        System.out.print("Ingrese el monto del prestamo: ");
        monto = teclado.nextDouble();

        if (monto < 50000) {
            cuota = monto * 0.03;
        } else {
            cuota = monto * 0.02;
        }

        System.out.println("La cuota a pagar es: $" + cuota);

        teclado.close();
    }
}