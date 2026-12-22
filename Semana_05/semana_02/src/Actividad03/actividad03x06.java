package Actividad03;

import java.util.Scanner;

public class actividad03x06 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        double presupuesto, gine, trauma, pedi;

        System.out.print("Ingrese el presupuesto anual: ");
        presupuesto = teclado.nextDouble();

        gine = presupuesto * 40 / 100;
        trauma = presupuesto * 30 / 100;
        pedi = presupuesto * 30 / 100;

        System.out.println("Ginecologia recibe: " + gine);
        System.out.println("Traumatologia recibe: " + trauma);
        System.out.println("Pediatria recibe: " + pedi);

        teclado.close();
    }
}