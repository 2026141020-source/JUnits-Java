package actividad02;

import java.util.Scanner;

public class semana04x_03 {

    public static double celsiusAFahrenheit(double celsius) {

        return (9.0 / 5.0) * celsius + 32;
    }

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.print("Ingrese la temperatura en Celsius: ");
        double celsius = teclado.nextDouble();

        double fahrenheit = celsiusAFahrenheit(celsius);

        System.out.println("Temperatura en Fahrenheit: " + fahrenheit);

        teclado.close();
    }
}