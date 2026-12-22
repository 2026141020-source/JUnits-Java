package Actividad03;

import java.util.Scanner;

public class actividad03x05 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        double salario, incremento, nuevo;

        System.out.print("Ingrese el salario anterior: ");
        salario = teclado.nextDouble();

        incremento = salario * 25 / 100;

        nuevo = salario + incremento;

        System.out.println("El nuevo salario es: " + nuevo);

        teclado.close();
    }
}