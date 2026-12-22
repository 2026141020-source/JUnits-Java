package Actividad03;

import java.util.Scanner;

public class  actividad03x04 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int edad;
        char sexo;
        double resultado;

        System.out.print("Ingrese su edad: ");
        edad = teclado.nextInt();

        System.out.print("Ingrese su sexo (M/F): ");
        sexo = teclado.next().charAt(0);

        if (sexo == 'M') {
            resultado = (220 - edad) / 10.0;
        } else {
            resultado = (210 - edad) / 10.0;
        }

        System.out.println("Numero de pulsaciones por cada 10 segundos: " + resultado);

        teclado.close();
    }
}