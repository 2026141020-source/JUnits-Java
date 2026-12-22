package actividad02;

import java.util.Scanner;

public class P4 {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        double pies;
        double yardas;
        double pulgadas;
        double centimetros;
        double metros;

        System.out.print("Ingrese la cantidad de pies: ");
        pies = entrada.nextDouble();

        yardas = pies / 3;
        pulgadas = pies * 12;
        centimetros = pulgadas * 2.54;
        metros = centimetros / 100;

        System.out.println("Yardas: " + yardas);
        System.out.println("Pies: " + pies);
        System.out.println("Pulgadas: " + pulgadas);
        System.out.println("Centimetros: " + centimetros);
        System.out.println("Metros: " + metros);

        entrada.close();
    }
}
