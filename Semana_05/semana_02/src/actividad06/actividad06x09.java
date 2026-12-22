package actividad06;

import java.util.Scanner;

public class actividad06x09{

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int tarjeta = 1;
        int numeroCenso;
        int edad;
        String sexo;
        String estadoCivil;

        while (tarjeta <= 1000) {

            System.out.println("\n==============================");
            System.out.println("TARJETA " + tarjeta);
            System.out.println("==============================");

            System.out.print("Ingrese numero de censo: ");
            numeroCenso = teclado.nextInt();

            System.out.print("Ingrese sexo (F/M): ");
            sexo = teclado.next();

            System.out.print("Ingrese edad: ");
            edad = teclado.nextInt();

            System.out.println("Ingrese estado civil:");
            System.out.println("a. Soltero");
            System.out.println("b. Casado");
            System.out.println("c. Viudo");
            System.out.println("d. Divorciado");
            System.out.print("Seleccione una opcion: ");
            estadoCivil = teclado.next();

            if (sexo.equalsIgnoreCase("F")
                    && edad >= 16
                    && edad <= 21
                    && estadoCivil.equalsIgnoreCase("a")) {

                System.out.println("Numero de censo: " + numeroCenso);
            }

            tarjeta++;
        }

        teclado.close();
    }
}
