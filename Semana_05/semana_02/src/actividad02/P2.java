package actividad02;

import java.util.Scanner;

public class P2 {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        double celsius, fahrenheit;

        System.out.print("Ingrese la temperatura en Celsius: ");
        celsius = entrada.nextDouble();

        fahrenheit = (9.0 / 5.0) * celsius + 32;

        System.out.println("Temperatura en Fahrenheit: " + fahrenheit);

        entrada.close();
    }
}