package actividad05;
import java.util.Scanner;
public class actividad05x13 {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        double tiempo;
        double suma = 0;
        double promedio;

        boolean hayMayor16 = false;
        boolean ningunoMayor16 = true;

        for (int i = 1; i <= 10; i++) {

            System.out.print("Ingrese el tiempo del dia "
                    + i + " en minutos: ");

            tiempo = teclado.nextDouble();

            suma = suma + tiempo;

            if (tiempo > 16) {
                hayMayor16 = true;
                ningunoMayor16 = false;
            }
        }

        promedio = suma / 10;

        if (ningunoMayor16 || hayMayor16 || promedio <= 15) {
            System.out.println("El atleta es APTO para la prueba de 5 kilometros.");
        } else {
            System.out.println("El atleta NO ES APTO para la prueba de 5 kilometros.");
        }

        System.out.println("Promedio de tiempos: " + promedio);

        teclado.close();
    }
}