package Actividad_01;

import java.util.Scanner;

public class Arroz_con_Huevo {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        double kilosArroz;
        double tazasAgua;
        double cantidadAceite;

        int tiempoArroz;
        int cantidadHuevos;
        int tiempoHuevo;

        System.out.println("=== PREPARAR ARROZ CON HUEVO ===");

        System.out.print("Ingrese los kilos de arroz: ");
        kilosArroz = entrada.nextDouble();

        System.out.print("Ingrese las tazas de agua: ");
        tazasAgua = entrada.nextDouble();

        System.out.print("Ingrese los minutos de coccion del arroz: ");
        tiempoArroz = entrada.nextInt();

        System.out.print("Ingrese la cantidad de aceite en mililitros: ");
        cantidadAceite = entrada.nextDouble();

        System.out.print("Ingrese la cantidad de huevos: ");
        cantidadHuevos = entrada.nextInt();

        System.out.print("Ingrese los minutos para freir los huevos: ");
        tiempoHuevo = entrada.nextInt();

        System.out.println();
        System.out.println("=== PREPARACION ===");

        System.out.println("1. Lavar el arroz.");
        System.out.println("2. Cocinar " + kilosArroz
                + " kg de arroz con " + tazasAgua
                + " tazas de agua durante "
                + tiempoArroz + " minutos.");

        System.out.println("3. Calentar "
                + cantidadAceite + " ml de aceite.");

        System.out.println("4. Freir "
                + cantidadHuevos + " huevos durante "
                + tiempoHuevo + " minutos.");

        System.out.println("5. Servir arroz con huevo.");

        System.out.println("Preparacion terminada.");

        entrada.close();
    }
}