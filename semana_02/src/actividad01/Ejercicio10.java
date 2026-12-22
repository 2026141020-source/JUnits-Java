package actividad01;


import java.util.Scanner;

public class Ejercicio10 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        double radio, altura;
        double area, volumen;

        System.out.print("¿Radio del Cilindro (en metros)? ");
        radio = teclado.nextDouble();

        System.out.print("¿Altura del Cilindro (en metros)? ");
        altura = teclado.nextDouble();

        area = 2 * Math.PI * radio * (radio + altura);

        volumen = Math.PI * radio * radio * altura;

        System.out.printf("Área del Cilindro: %.3f metros cuadrados%n", area);
        System.out.printf("Volumen del Cilindro: %.3f metros cúbicos%n", volumen);

        teclado.close();
    }
}