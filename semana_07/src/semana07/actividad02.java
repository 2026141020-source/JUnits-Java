
package semana07;

import java.util.Scanner;
import java.util.Random;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Iterator;

public class actividad02 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        Random rdn = new Random();

        String[] palabras = {
            "secuencial", "aleatorio", "letra", "numero",
            "frio", "calor", "alto", "bajo", "dibujo",
            "redaccion", "grande", "pequeno", "montana", "rio"
        };

        ArrayList<String> xA = new ArrayList<>();
        LinkedList<String> xB = new LinkedList<>();

        int n, pos;

        System.out.print("Ingrese la cantidad de cadenas: ");
        n = teclado.nextInt();

        for (int i = 0; i < n; i++) {
            pos = rdn.nextInt(palabras.length);

            xA.add(palabras[pos]);
            xB.add(palabras[pos]);
        }

        System.out.println("\nARRAYLIST CON ITERADOR");
        Iterator<String> itA = xA.iterator();

        while (itA.hasNext()) {
            System.out.print(itA.next() + " ");
        }

        System.out.println("\n\nARRAYLIST POR POSICION");

        for (int i = 0; i < xA.size(); i++) {
            System.out.print(xA.get(i) + " ");
        }

        System.out.println("\n\nARRAYLIST CON TOSTRING");
        System.out.println(xA.toString());

        System.out.println("\nLINKEDLIST CON ITERADOR");
        Iterator<String> itB = xB.iterator();

        while (itB.hasNext()) {
            System.out.print(itB.next() + " ");
        }

        System.out.println("\n\nLINKEDLIST POR POSICION");

        for (int i = 0; i < xB.size(); i++) {
            System.out.print(xB.get(i) + " ");
        }

        System.out.println("\n\nLINKEDLIST CON TOSTRING");
        System.out.println(xB.toString());

        teclado.close();
    }
}
