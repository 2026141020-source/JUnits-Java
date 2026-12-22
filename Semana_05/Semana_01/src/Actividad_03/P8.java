
//P8. Ejercicio: realiza un programa que genere letras aleatoriamente y determine si son vocales o consonantes.

//CODIGO FUNCIONADO 

package Actividad_03;

import java.util.Random;

public class P8 {

    public static void main(String[] args) {

        Random aleatorio = new Random();

        char letra = (char) ('a' + aleatorio.nextInt(26));

        System.out.println("Letra generada: " + letra);

        if (letra == 'a' || letra == 'e' || letra == 'i' || letra == 'o' || letra == 'u') {
            System.out.println("Es una vocal");
        } else {
            System.out.println("Es una consonante");
        }
    }
}