
package semana07;

import java.util.Scanner;
import java.util.Random;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Iterator;

public class actividad07 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        Random rdn = new Random();

        ArrayList<Integer> xA = new ArrayList<>();
        LinkedList<Integer> xB = new LinkedList<>();

        int n, num;

        System.out.print("Ingrese la cantidad de numeros: ");
        n = teclado.nextInt();

        for (int i = 0; i < n; i++) {
            num = rdn.nextInt(11) + 10;

            xA.add(num);
            xB.add(num);
        }

        System.out.println("\nLISTA ARRAYLIST CON ITERADOR");
        Iterator<Integer> itA = xA.iterator();

        while (itA.hasNext()) {
            System.out.print(itA.next() + " ");
        }

        System.out.println("\n\nLISTA ARRAYLIST POR POSICION");

        for (int i = 0; i < xA.size(); i++) {
            System.out.print(xA.get(i) + " ");
        }

        System.out.println("\n\nLISTA ARRAYLIST CON TOSTRING");
        System.out.println(xA.toString());

        System.out.println("\nLISTA LINKEDLIST CON ITERADOR");
        Iterator<Integer> itB = xB.iterator();

        while (itB.hasNext()) {
            System.out.print(itB.next() + " ");
        }

        System.out.println("\n\nLISTA LINKEDLIST POR POSICION");

        for (int i = 0; i < xB.size(); i++) {
            System.out.print(xB.get(i) + " ");
        }

        System.out.println("\n\nLISTA LINKEDLIST CON TOSTRING");
        System.out.println(xB.toString());

        teclado.close();
    }
}
