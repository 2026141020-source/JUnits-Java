package actividad04;

import java.util.Scanner;

public class actividad04x10{

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        double dia1;
        double dia2;
        double dia3;
        double dia4;
        double dia5;

        double promedio;
        double gananciaDiaria;
        double perdidaProduccion;
        double multa;
        double perdidaTotal;

        System.out.print("Ingrese los puntos IMECA del dia 1: ");
        dia1 = teclado.nextDouble();

        System.out.print("Ingrese los puntos IMECA del dia 2: ");
        dia2 = teclado.nextDouble();

        System.out.print("Ingrese los puntos IMECA del dia 3: ");
        dia3 = teclado.nextDouble();

        System.out.print("Ingrese los puntos IMECA del dia 4: ");
        dia4 = teclado.nextDouble();

        System.out.print("Ingrese los puntos IMECA del dia 5: ");
        dia5 = teclado.nextDouble();

        System.out.print("Ingrese la ganancia diaria: ");
        gananciaDiaria = teclado.nextDouble();

        promedio = (dia1 + dia2 + dia3 + dia4 + dia5) / 5;

        if (promedio > 170) {

            perdidaProduccion = gananciaDiaria * 7;
            multa = gananciaDiaria * 0.50;
            perdidaTotal = perdidaProduccion + multa;

        } else {

            perdidaTotal = 0;
        }

        System.out.println("Promedio de puntos IMECA: " + promedio);
        System.out.println("Dinero perdido: $" + perdidaTotal);

        teclado.close();
    }
}