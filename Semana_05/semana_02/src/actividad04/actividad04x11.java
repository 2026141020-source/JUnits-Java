package actividad04;

import java.util.Scanner;

public class actividad04x11 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        double precioInicial;
        double porcentajeDevaluacion;
        double porcentajeIncremento;
        double valorAuto;
        double valorTerreno;
        double devaluacion;
        double incrementoTerreno;

        System.out.print("Ingrese el precio inicial: ");
        precioInicial = teclado.nextDouble();

        System.out.print("Ingrese el porcentaje de devaluacion anual del automovil: ");
        porcentajeDevaluacion = teclado.nextDouble();

        System.out.print("Ingrese el porcentaje de incremento anual del terreno: ");
        porcentajeIncremento = teclado.nextDouble();

        valorAuto = precioInicial
                * Math.pow(1 - porcentajeDevaluacion / 100, 3);

        valorTerreno = precioInicial
                * Math.pow(1 + porcentajeIncremento / 100, 3);

        devaluacion = precioInicial - valorAuto;

        incrementoTerreno = valorTerreno - precioInicial;

        if (devaluacion <= incrementoTerreno / 2) {

            System.out.println("Debe comprar el automovil.");

        } else {

            System.out.println("No debe comprar el automovil.");
        }

        System.out.println("Valor del automovil despues de 3 años: $" + valorAuto);
        System.out.println("Valor del terreno despues de 3 años: $" + valorTerreno);
        System.out.println("Devaluacion del automovil: $" + devaluacion);
        System.out.println("Incremento del terreno: $" + incrementoTerreno);

        teclado.close();
    }
}