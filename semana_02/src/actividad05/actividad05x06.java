package actividad05;

import java.util.Scanner;

public class actividad05x06{

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        double capitalActual;
        double prestamo;
        double nuevoCapital;
        double resto;
        double insumos;
        double incentivos;

        System.out.print("Ingrese el capital actual: ");
        capitalActual = teclado.nextDouble();

        if (capitalActual < 0) {
            prestamo = 10000 - capitalActual;
        } else {
            if (capitalActual <= 20000) {
                prestamo = 20000 - capitalActual;
            } else {
                prestamo = 0;
            }
        }

        nuevoCapital = capitalActual + prestamo;

        resto = nuevoCapital - 5000 - 2000;

        insumos = resto / 2;

        incentivos = resto / 2;

        System.out.println("Cantidad solicitada al banco: $" + prestamo);
        System.out.println("Cantidad para equipo de computo: $5000");
        System.out.println("Cantidad para mobiliario: $2000");
        System.out.println("Cantidad para insumos: $" + insumos);
        System.out.println("Cantidad para incentivos al personal: $" + incentivos);

        teclado.close();
    }
}