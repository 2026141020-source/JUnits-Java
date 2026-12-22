package actividad05;

import java.util.Scanner;

public class actividad05x03 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        String respuesta;

        System.out.println("1. ¿Colon descubrio America? (Si/No)");
        respuesta = teclado.nextLine();

        if (respuesta.equalsIgnoreCase("Si")) {

            System.out.println("2. ¿La independencia de Mexico fue en el año 1810? (Si/No)");
            respuesta = teclado.nextLine();

            if (respuesta.equalsIgnoreCase("Si")) {

                System.out.println("3. ¿The Doors fue un grupo de rock americano? (Si/No)");
                respuesta = teclado.nextLine();

                if (respuesta.equalsIgnoreCase("Si")) {
                    System.out.println("¡GANASTE!");
                } else {
                    System.out.println("PERDISTE");
                }

            } else {
                System.out.println("PERDISTE");
            }

        } else {
            System.out.println("PERDISTE");
        }

        teclado.close();
    }
}
