package Actividad03;

import java.util.Scanner;

public class actividad03x03 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        double presion, volumen, temperatura, masa;

        System.out.print("Ingrese la presion: ");
        presion = teclado.nextDouble();

        System.out.print("Ingrese el volumen: ");
        volumen = teclado.nextDouble();

        System.out.print("Ingrese la temperatura: ");
        temperatura = teclado.nextDouble();

        masa = (presion * volumen) / (0.37 * (temperatura + 460));

        System.out.println("La masa de aire es: " + masa);

        teclado.close();
    }
}