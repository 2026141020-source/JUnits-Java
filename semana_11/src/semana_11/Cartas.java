
package semana_11;

import java.util.Random;
import java.util.Scanner;

public class Cartas {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int[] numeros = {1, 2, 3, 4, 5, 6, 7, 10, 11, 12};
        String[] palos = {"oros", "copas", "espadas", "bastos"};

        int opcion;

        do {
            System.out.println("\n===== BARAJA ESPAÑOLA =====");
            System.out.println("0. Salir del programa");
            System.out.println("1. Extraer una carta");
            System.out.print("Seleccione una opcion: ");

            opcion = sc.nextInt();

            switch (opcion) {
                case 0:
                    System.out.println("Programa finalizado.");
                    break;

                case 1:
                    int numero = numeros[random.nextInt(numeros.length)];
                    String palo = palos[random.nextInt(palos.length)];

                    System.out.println("Carta extraida: " + numero + " de " + palo);
                    break;

                default:
                    System.out.println("Opcion incorrecta.");
            }

        } while (opcion != 0);

        sc.close();
    }
}

