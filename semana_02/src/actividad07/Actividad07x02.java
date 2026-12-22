package actividad07;

import java.util.Scanner;

public class Actividad07x02 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int n;
        int obrero = 1;

        double horas;
        double horasExtra;
        double salario;

        System.out.print("Ingrese cantidad de obreros: ");
        n = teclado.nextInt();

        while (obrero <= n) {

            System.out.println("\n==============================");
            System.out.println("OBRERO " + obrero);
            System.out.println("==============================");

            System.out.print("Ingrese horas trabajadas: ");
            horas = teclado.nextDouble();

            if (horas <= 40) {

                salario = horas * 20;

            } else {

                horasExtra = horas - 40;
                salario = (40 * 20) + (horasExtra * 25);

            }

            System.out.println("Salario semanal: $" + salario);

            obrero++;
        }

        teclado.close();
    }
}