package actividad03_Pilas;


import java.util.ArrayList;
import java.util.Scanner;

public class ejercicio02 {

    public static boolean verificar(String texto) {

        ArrayList<Character> pila = new ArrayList<>();
        boolean separador = false;

        for (int i = 0; i < texto.length(); i++) {

            char letra = texto.charAt(i);

            if (letra == '&') {


                if (separador) {
                    return false;
                }

                separador = true;

            } else if (!separador) {

        
                pila.add(letra);

            } else {

          
                if (pila.isEmpty()) {
                    return false;
                }

                char cima = pila.remove(pila.size() - 1);

                if (letra != cima) {
                    return false;
                }
            }
        }

        return separador && pila.isEmpty();
    }

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.print("Ingrese una cadena de la forma x&y: ");
        String texto = teclado.nextLine();

        if (verificar(texto)) {
            System.out.println("Correcto: y es la inversa de x.");
        } else {
            System.out.println("Incorrecto: no cumple la forma x&y.");
        }

        teclado.close();
    }
}