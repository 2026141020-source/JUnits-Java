package actividad05;

import java.util.Scanner;

public class actividad05x14{
	

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        String animal;
        int muestras;
        double edad;

        int cat1 = 0;
        int cat2 = 0;
        int cat3 = 0;

        double por1;
        double por2;
        double por3;

        System.out.println("Seleccione el animal:");
        System.out.println("1. Elefantes");
        System.out.println("2. Jirafas");
        System.out.println("3. Chimpances");
        System.out.print("Ingrese una opcion: ");

        int opcion = teclado.nextInt();

        if (opcion == 1) {

            animal = "Elefantes";
            muestras = 20;

        } else if (opcion == 2) {

            animal = "Jirafas";
            muestras = 15;

        } else {

            animal = "Chimpances";
            muestras = 40;
        }

        System.out.println("\nAnimal seleccionado: " + animal);
        System.out.println("Cantidad de muestras: " + muestras);

        for (int i = 1; i <= muestras; i++) {

            System.out.print("Ingrese la edad del animal "
                    + i + ": ");

            edad = teclado.nextDouble();

            if (edad <= 1) {

                cat1++;

            } else if (edad < 3) {

                cat2++;

            } else {

                cat3++;
            }
        }

        por1 = cat1 * 100.0 / muestras;
        por2 = cat2 * 100.0 / muestras;
        por3 = cat3 * 100.0 / muestras;

        System.out.println("\n===== RESULTADOS =====");
        System.out.println("0 a 1 año: " + por1 + "%");
        System.out.println("Mas de 1 y menos de 3 años: " + por2 + "%");
        System.out.println("3 años o mas: " + por3 + "%");

        teclado.close();
    }
}
