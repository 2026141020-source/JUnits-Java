package actividad05;

import java.util.Scanner;

public class actividad05x12{
	

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        double puntos;
        double suma;
        double promedio;
        double menor;
        double mayor;

        System.out.print("Ingrese los puntos contaminantes del automovil 1: ");
        puntos = teclado.nextDouble();

        suma = puntos;
        menor = puntos;
        mayor = puntos;

        for (int i = 2; i <= 25; i++) {

            System.out.print("Ingrese los puntos contaminantes del automovil "
                    + i + ": ");
            puntos = teclado.nextDouble();

            suma = suma + puntos;

            if (puntos < menor) {
                menor = puntos;
            }

            if (puntos > mayor) {
                mayor = puntos;
            }
        }

        promedio = suma / 25;

        System.out.println("\n===== RESULTADOS =====");
        System.out.println("Promedio de puntos contaminantes: " + promedio);
        System.out.println("Menor cantidad de puntos contaminantes: " + menor);
        System.out.println("Mayor cantidad de puntos contaminantes: " + mayor);

        teclado.close();
    }
}