package actividad02;

import java.util.Scanner;

public class P6 {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int hectometros;
        int decametros;
        int metros;
        int decimetros;

        System.out.print("Ingrese los hectometros: ");
        hectometros = entrada.nextInt();

        System.out.print("Ingrese los decametros: ");
        decametros = entrada.nextInt();

        System.out.print("Ingrese los metros: ");
        metros = entrada.nextInt();

        decimetros = (hectometros * 1000)
                   + (decametros * 100)
                   + (metros * 10);

        System.out.println("Longitud en decimetros: " + decimetros);

        entrada.close();
    }
}