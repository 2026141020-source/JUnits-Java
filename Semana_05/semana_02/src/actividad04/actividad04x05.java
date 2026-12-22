package actividad04;
import java.util.Scanner;

public class actividad04x05 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int numeroMaterias;
        double costoMateria;
        double promedio;
        double colegiatura;
        double descuento;
        double igv;
        double total;

        System.out.print("Ingrese el numero de materias: ");
        numeroMaterias = teclado.nextInt();

        System.out.print("Ingrese el costo de cada materia: ");
        costoMateria = teclado.nextDouble();

        System.out.print("Ingrese el promedio del ultimo periodo: ");
        promedio = teclado.nextDouble();

        colegiatura = numeroMaterias * costoMateria;

        if (promedio >= 18) {

            descuento = colegiatura * 0.30;
            total = colegiatura - descuento;

        } else {

            igv = colegiatura * 0.18;
            total = colegiatura + igv;
        }

        System.out.println("La colegiatura es: $" + colegiatura);
        System.out.println("El total a pagar es: $" + total);

        teclado.close();
    }
}