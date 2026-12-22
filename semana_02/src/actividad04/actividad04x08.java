package actividad04;
import java.util.Scanner;

public class actividad04x08 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        double hipoteca;
        double inversionTotal;
        double resto;
        double aportePersona;
        double aporteSocio;

        System.out.print("Ingrese el monto de la hipoteca: ");
        hipoteca = teclado.nextDouble();

        System.out.print("Ingrese la inversion total: ");
        inversionTotal = teclado.nextDouble();

        if (hipoteca < 1000000) {

            aportePersona = inversionTotal * 0.50;
            aporteSocio = inversionTotal * 0.50;

        } else {

            resto = inversionTotal - hipoteca;

            aporteSocio = resto / 2;
            aportePersona = hipoteca + (resto / 2);
        }

        System.out.println("Aporte de la persona: $" + aportePersona);
        System.out.println("Aporte del socio: $" + aporteSocio);

        teclado.close();
    }
}
