package actividad02;
import java.util.Scanner;

public class P3 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        double a, b, c;
        double d, e, f;
        double x, y;
        double denominador;

        System.out.print("Ingrese a: ");
        a = entrada.nextDouble();

        System.out.print("Ingrese b: ");
        b = entrada.nextDouble();

        System.out.print("Ingrese c: ");
        c = entrada.nextDouble();

        System.out.print("Ingrese d: ");
        d = entrada.nextDouble();

        System.out.print("Ingrese e: ");
        e = entrada.nextDouble();

        System.out.print("Ingrese f: ");
        f = entrada.nextDouble();

        denominador = (a * e) - (b * d);

        if (denominador != 0) {

            x = ((c * e) - (b * f)) / denominador;
            y = ((a * f) - (c * d)) / denominador;

            System.out.println("Valor de x: " + x);
            System.out.println("Valor de y: " + y);

        } else {
            System.out.println("El sistema no tiene una solucion unica.");
        }

        entrada.close();
    }
}