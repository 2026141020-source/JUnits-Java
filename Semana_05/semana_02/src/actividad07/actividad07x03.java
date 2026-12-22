package actividad07;

import java.util.Scanner;

public class actividad07x03 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int n;
        int persona = 1;
        int hombres = 0;
        int mujeres = 0;
        String sexo;

        System.out.print("Ingrese cantidad de personas: ");
        n = teclado.nextInt();

        while (persona <= n) {

            System.out.println("\nPersona " + persona);
            System.out.print("Ingrese sexo (H = Hombre, M = Mujer): ");
            sexo = teclado.next();

            if (sexo.equalsIgnoreCase("H")) {

                hombres++;

            } else {

                if (sexo.equalsIgnoreCase("M")) {

                    mujeres++;

                }
            }

            persona++;
        }

        System.out.println("\n==============================");
        System.out.println("RESULTADO");
        System.out.println("==============================");
        System.out.println("Cantidad de hombres: " + hombres);
        System.out.println("Cantidad de mujeres: " + mujeres);

        teclado.close();
    }
}