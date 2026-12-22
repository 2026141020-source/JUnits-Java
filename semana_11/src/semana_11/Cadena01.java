
package semana_11;

import java.util.Scanner;

public class Cadena01 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] nombres = {"Ana", "Luis", "Carlos", "Maria", "Pedro"};

        System.out.print("Ingrese el nombre a buscar: ");
        String buscar = sc.nextLine();

        int posicion = -1;

        for (int i = 0; i < nombres.length; i++) {
            if (nombres[i].equalsIgnoreCase(buscar)) {
                posicion = i;
                break;
            }
        }

        if (posicion != -1) {
            System.out.println("Nombre encontrado en la posicion: " + posicion);
        } else {
            System.out.println("Nombre no encontrado.");
        }

        sc.close();
    }
}
