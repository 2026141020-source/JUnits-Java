package Actividad03;
import java.util.Scanner;

public class actividad03x01 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        double soles, tipoCambio, dolares;

        System.out.print("Ingrese cantidad en soles: ");
        soles = teclado.nextDouble();

        System.out.print("Ingrese tipo de cambio: ");
        tipoCambio = teclado.nextDouble();

        dolares = soles / tipoCambio;

        System.out.println("Equivalencia en dolares: " + dolares);

        teclado.close();
    }
}