package Actividad03;

import java.util.Scanner;

public class Ejercicio04 {

    public static double areaCirculo(double radio) {
        return Math.PI * Math.pow(radio, 2);
    }

    public static double areaCuadrado(double lado) {
        return Math.pow(lado, 2);
    }

    public static double areaRectangulo(double base, double altura) {
        return base * altura;
    }

    public static double areaTriangulo(double base, double altura) {
        return (base * altura) / 2;
    }

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int opcion;
        double area = 0;

        System.out.println("==============================");
        System.out.println("       CALCULO DE AREAS");
        System.out.println("==============================");
        System.out.println("1. Círculo");
        System.out.println("2. Cuadrado");
        System.out.println("3. Rectángulo");
        System.out.println("4. Triángulo");
        System.out.print("Seleccione una opción: ");

        opcion = teclado.nextInt();

        switch (opcion) {

            case 1:
                System.out.print("Ingrese el radio: ");
                double radio = teclado.nextDouble();

                area = areaCirculo(radio);
                break;

            case 2:
                System.out.print("Ingrese el lado: ");
                double lado = teclado.nextDouble();

                area = areaCuadrado(lado);
                break;

            case 3:
                System.out.print("Ingrese la base: ");
                double baseRectangulo = teclado.nextDouble();

                System.out.print("Ingrese la altura: ");
                double alturaRectangulo = teclado.nextDouble();

                area = areaRectangulo(baseRectangulo, alturaRectangulo);
                break;

            case 4:
                System.out.print("Ingrese la base: ");
                double baseTriangulo = teclado.nextDouble();

                System.out.print("Ingrese la altura: ");
                double alturaTriangulo = teclado.nextDouble();

                area = areaTriangulo(baseTriangulo, alturaTriangulo);
                break;

            default:
                System.out.println("Opción no válida.");
                teclado.close();
                return;
        }

        System.out.println("Área = " + area);

        teclado.close();
    }
}