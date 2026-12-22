package Actividad_02;

public class Ejercicio03 {

    public static void main(String[] args) {

        // Declaramos las variables
    	
        int a = 10;
        int b = 20;

        // Mostramos los valores iniciales
        
        System.out.println("Valores iniciales:");
        System.out.println("a = " + a);
        System.out.println("b = " + b);

        // Intercambiamos los valores usando una variable auxiliar
        
        int auxiliar = a;
        a = b;
        b = auxiliar;

        // Mostramos los valores después del intercambio
        
        System.out.println();
        System.out.println("Valores después del intercambio:");
        System.out.println("a = " + a);
        System.out.println("b = " + b);
    }
}