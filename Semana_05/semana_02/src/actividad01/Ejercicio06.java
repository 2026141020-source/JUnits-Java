package actividad01;
import java.util.Scanner;

public class Ejercicio06 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int chicos;
        int chicas;
        int total;
        double porcentajeChicos;
        double porcentajeChicas;

        System.out.print("¿Número de Chicos? ");
        chicos = teclado.nextInt();

        System.out.print("¿Número de Chicas? ");
        chicas = teclado.nextInt();

        total = chicos + chicas;

        porcentajeChicos = chicos * 100.0 / total;
        porcentajeChicas = chicas * 100.0 / total;

        System.out.printf("Porcentaje de Chicos: %.2f%%%n", porcentajeChicos);
        System.out.printf("Porcentaje de Chicas: %.2f%%%n", porcentajeChicas);

        teclado.close();
    }
}

