package actividad01;
import java.util.Scanner;

public class Ejercicio08 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        double radio;
        double perimetro;
        double area;

        System.out.print("¿Radio del Círculo (en metros)? ");
        radio = teclado.nextDouble();

        perimetro = 2 * Math.PI * radio;
        area = Math.PI * radio * radio;

        System.out.printf("Perímetro del Círculo: %.2f metros%n", perimetro);
        System.out.printf("Área del Círculo: %.2f metros cuadrados%n", area);

        teclado.close();
    }
}

