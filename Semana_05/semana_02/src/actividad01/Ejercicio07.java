package actividad01;
import java.util.Scanner;

public class Ejercicio07 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        double base;
        double altura;
        double perimetro;
        double area;

        System.out.print("¿Base del Rectángulo (en metros)? ");
        base = teclado.nextDouble();

        System.out.print("¿Altura del Rectángulo (en metros)? ");
        altura = teclado.nextDouble();

        perimetro = 2 * base + 2 * altura;
        area = base * altura;

        System.out.printf("Perímetro del Rectángulo: %.2f metros%n", perimetro);
        System.out.printf("Área del Rectángulo: %.2f metros cuadrados%n", area);

        teclado.close();
    }
}


