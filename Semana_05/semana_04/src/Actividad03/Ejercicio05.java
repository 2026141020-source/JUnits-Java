package Actividad03;

import java.util.Scanner;

public class Ejercicio05 {

    public static boolean palindromo(String texto) {

        String invertido = "";

        for (int i = texto.length() - 1; i >= 0; i--) {
            invertido += texto.charAt(i);
        }

        return texto.equalsIgnoreCase(invertido);
    }

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.print("Ingrese una cadena: ");
        String texto = teclado.nextLine();

        boolean resultado = palindromo(texto);

        System.out.println("¿Es palíndromo?: " + resultado);

        teclado.close();
    }
}