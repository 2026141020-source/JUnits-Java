package actividad01;

import java.util.Scanner;

public class Ejercicio03 {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int A;
        int B;
        int auxiliar;

       
        System.out.print("¿Número Entero A? ");
        A = entrada.nextInt();

      
        System.out.print("¿Número Entero B? ");
        B = entrada.nextInt();

        
        System.out.println("ANTES DEL INTERCAMBIO:");
        System.out.println("A = " + A + " y B = " + B);

    
        auxiliar = A;
        A = B;
        B = auxiliar;

       
        System.out.println("DESPUÉS DEL INTERCAMBIO:");
        System.out.println("A = " + A + " y B = " + B);

        entrada.close();
    }
}


