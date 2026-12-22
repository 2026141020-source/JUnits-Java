package actividad02;

import java.util.Scanner;

public class P5 {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        double radio, altura;
        double areaLateral, volumen;

        System.out.print("Ingrese el radio del cilindro: ");
        radio = entrada.nextDouble();

        System.out.print("Ingrese la altura del cilindro: ");
        altura = entrada.nextDouble();

        areaLateral = 2 * Math.PI * radio * altura;
        volumen = Math.PI * radio * radio * altura;

        System.out.println("Area lateral: " + areaLateral);
        System.out.println("Volumen: " + volumen);

        entrada.close();
    }
}