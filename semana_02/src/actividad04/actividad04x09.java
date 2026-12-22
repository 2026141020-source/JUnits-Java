package actividad04;

import java.util.Scanner;

public class actividad04x09{

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        double hectareas;
        double superficie;
        double areaPino;
        double areaEucalipto;
        double areaCedro;
        double pinos;
        double eucaliptos;
        double cedros;

        System.out.print("Ingrese el numero de hectareas: ");
        hectareas = teclado.nextDouble();

        superficie = hectareas * 10000;

        if (superficie > 1000000) {

            areaPino = superficie * 0.70;
            areaEucalipto = superficie * 0.20;
            areaCedro = superficie * 0.10;

        } else {

            areaPino = superficie * 0.50;
            areaEucalipto = superficie * 0.30;
            areaCedro = superficie * 0.20;
        }

        pinos = (areaPino / 10) * 8;
        eucaliptos = (areaEucalipto / 15) * 15;
        cedros = (areaCedro / 18) * 10;

        System.out.println("Numero de pinos: " + pinos);
        System.out.println("Numero de eucaliptos: " + eucaliptos);
        System.out.println("Numero de cedros: " + cedros);

        teclado.close();
    }
}