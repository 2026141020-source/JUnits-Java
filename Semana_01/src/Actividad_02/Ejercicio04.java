package Actividad_02;

public class Ejercicio04 {

    public static void main(String[] args) {

        // Declaramos las variables
        int X = 1;
        int Y = 2;
        double N = 4.7;
        double M = 3.2;

        // Mostramos el valor de cada variable
        
        System.out.println("X = " + X);
        System.out.println("Y = " + Y);
        System.out.println("N = " + N);
        System.out.println("M = " + M);

        // Operaciones de X e Y
        
        System.out.println();
        System.out.println("X + Y = " + (X + Y));
        System.out.println("X - Y = " + (X - Y));
        System.out.println("X * Y = " + (X * Y));
        System.out.println("X / Y = " + (X / Y));
        System.out.println("X % Y = " + (X % Y));

        // Operaciones de N y M
        
        System.out.println();
        System.out.println("N + M = " + (N + M));
        System.out.println("N - M = " + (N - M));
        System.out.println("N * M = " + (N * M));
        System.out.println("N / M = " + (N / M));
        System.out.println("N % M = " + (N % M));

        // Otras operaciones
        
        System.out.println();
        System.out.println("X + N = " + (X + N));
        System.out.println("Y / M = " + (Y / M));
        System.out.println("Y % M = " + (Y % M));

        // Doble de cada variable
        
        
        System.out.println();
        System.out.println("Doble de X = " + (X * 2));
        System.out.println("Doble de Y = " + (Y * 2));
        System.out.println("Doble de N = " + (N * 2));
        System.out.println("Doble de M = " + (M * 2));

        // Suma de todas las variables
        
        System.out.println();
        System.out.println("Suma de todas las variables = " + (X + Y + N + M));

        // Producto de todas las variables
        
        System.out.println("Producto de todas las variables = " + (X * Y * N * M));
    }
}