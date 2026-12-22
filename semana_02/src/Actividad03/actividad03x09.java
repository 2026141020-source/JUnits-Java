package Actividad03;

import java.util.Scanner;

public class actividad03x09 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        double inv1, inv2, inv3, total;
        double por1, por2, por3;

        System.out.print("Ingrese la inversion de la persona 1: ");
        inv1 = teclado.nextDouble();

        System.out.print("Ingrese la inversion de la persona 2: ");
        inv2 = teclado.nextDouble();

        System.out.print("Ingrese la inversion de la persona 3: ");
        inv3 = teclado.nextDouble();

        total = inv1 + inv2 + inv3;

        por1 = inv1 * 100 / total;
        por2 = inv2 * 100 / total;
        por3 = inv3 * 100 / total;

        System.out.println("Porcentaje de la persona 1: " + por1 + "%");
        System.out.println("Porcentaje de la persona 2: " + por2 + "%");
        System.out.println("Porcentaje de la persona 3: " + por3 + "%");

        teclado.close();
    }
}
