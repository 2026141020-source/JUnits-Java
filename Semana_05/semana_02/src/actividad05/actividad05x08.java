package actividad05;


import java.util.Scanner;

public class actividad05x08 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        double promedio;
        int reprobadas;
        String tipoAlumno;

        double unidades;
        double precioPor5;
        double descuento;
        double costo;
        double montoDescuento;
        double totalPagar;

        System.out.print("Ingrese el promedio: ");
        promedio = teclado.nextDouble();

        teclado.nextLine();

        System.out.print("Ingrese el tipo de alumno (Preparatoria/Profesional): ");
        tipoAlumno = teclado.nextLine();

        System.out.print("Ingrese el numero de materias reprobadas: ");
        reprobadas = teclado.nextInt();

        if (tipoAlumno.equalsIgnoreCase("Preparatoria")) {

            if (promedio >= 9.5) {
                unidades = 55;
                descuento = 0.25;

            } else if (promedio >= 9) {
                unidades = 50;
                descuento = 0.10;

            } else if (promedio > 7) {
                unidades = 50;
                descuento = 0;

            } else {
                if (reprobadas <= 3) {
                    unidades = 45;
                } else {
                    unidades = 40;
                }

                descuento = 0;
            }

            precioPor5 = 180;

        } else {

            unidades = 55;
            precioPor5 = 300;

            if (promedio >= 9.5) {
                descuento = 0.20;
            } else {
                descuento = 0;
            }
        }

        costo = (unidades / 5) * precioPor5;

        montoDescuento = costo * descuento;

        totalPagar = costo - montoDescuento;

        System.out.println("Unidades a cursar: " + unidades);
        System.out.println("Costo antes del descuento: $" + costo);
        System.out.println("Descuento: $" + montoDescuento);
        System.out.println("Total a pagar: $" + totalPagar);

        teclado.close();
    }
}