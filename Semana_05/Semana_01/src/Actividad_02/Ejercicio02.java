package Actividad_02;

public class Ejercicio02 {

    public static void main(String[] args) {

        // Declaración y asignación de variables
    	
        int xN = 40;
        double xA = 20;
        char xC = 'a';

        // Mostrar el valor de cada variable
        
        System.out.println("Variable N = " + xN);
        System.out.println("Variable A = " + xA);
        System.out.println("Variable C = " + xC);

        // Mostrar la suma de xN + xA
        
        System.out.println(xN + " + " + xA + " = " + (xN + xA));

        // Mostrar la diferencia de xA - xN
        
        System.out.println(xA + " - " + xN + " = " + (xA - xN));

        // Mostrar el valor numérico correspondiente al carácter
        
        System.out.println("Valor numérico del carácter " + xC + " = " + (int) xC);
    }
}