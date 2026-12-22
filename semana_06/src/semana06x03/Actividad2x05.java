package semana06x03;


import java.util.Scanner;

public class Actividad2x05 {

    static Scanner teclado = new Scanner(System.in);

    public static String leerFrase(String mensaje, int longitudMaxima) {
        String frase;

        do {
            System.out.print(mensaje);
            frase = teclado.nextLine();

            if (frase.length() > longitudMaxima) {
                System.out.println("Error: la frase no debe superar "
                        + longitudMaxima + " caracteres.");
            }

        } while (frase.length() > longitudMaxima);

        return frase;
    }

    public static void main(String[] args) {

        int opcion;

        do {
            System.out.println("\n===== MENÚ =====");
            System.out.println("0) Salir del programa");
            System.out.println("1) Convertir a letras mayúsculas");
            System.out.println("2) Convertir a letras minúsculas");
            System.out.print("Elige una opción: ");

            opcion = teclado.nextInt();
            teclado.nextLine();

            if (opcion < 0 || opcion > 2) {
                System.out.println(
                    "La opción de menú debe estar comprendida entre 0 y 2.");
            } else if (opcion == 1) {

                String frase = leerFrase("Escribe una frase: ", 60);
                String resultado = frase.toUpperCase();

                System.out.println("Frase en mayúsculas: " + resultado);

            } else if (opcion == 2) {

                String frase = leerFrase("Escribe una frase: ", 60);
                String resultado = frase.toLowerCase();

                System.out.println("Frase en minúsculas: " + resultado);

            }

        } while (opcion != 0);

        System.out.println("Programa finalizado.");
        teclado.close();
    }
}
