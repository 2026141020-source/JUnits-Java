package actividad05;

import java.util.Scanner;

public class actividad05x10 {
	

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int edad;
        double peso;

        int contNinos = 0;
        int contJovenes = 0;
        int contAdultos = 0;
        int contViejos = 0;

        double sumaNinos = 0;
        double sumaJovenes = 0;
        double sumaAdultos = 0;
        double sumaViejos = 0;

        double promNinos;
        double promJovenes;
        double promAdultos;
        double promViejos;

        for (int i = 1; i <= 50; i++) {

            System.out.println("\nPersona " + i);

            System.out.print("Ingrese la edad: ");
            edad = teclado.nextInt();

            System.out.print("Ingrese el peso: ");
            peso = teclado.nextDouble();

            if (edad <= 12) {

                contNinos++;
                sumaNinos = sumaNinos + peso;

            } else if (edad <= 29) {

                contJovenes++;
                sumaJovenes = sumaJovenes + peso;

            } else if (edad <= 59) {

                contAdultos++;
                sumaAdultos = sumaAdultos + peso;

            } else {

                contViejos++;
                sumaViejos = sumaViejos + peso;
            }
        }

        if (contNinos > 0) {
            promNinos = sumaNinos / contNinos;
        } else {
            promNinos = 0;
        }

        if (contJovenes > 0) {
            promJovenes = sumaJovenes / contJovenes;
        } else {
            promJovenes = 0;
        }

        if (contAdultos > 0) {
            promAdultos = sumaAdultos / contAdultos;
        } else {
            promAdultos = 0;
        }

        if (contViejos > 0) {
            promViejos = sumaViejos / contViejos;
        } else {
            promViejos = 0;
        }

        System.out.println("\n===== RESULTADOS =====");
        System.out.println("Promedio de peso de niños: " + promNinos);
        System.out.println("Promedio de peso de jovenes: " + promJovenes);
        System.out.println("Promedio de peso de adultos: " + promAdultos);
        System.out.println("Promedio de peso de viejos: " + promViejos);

        teclado.close();
    }
}