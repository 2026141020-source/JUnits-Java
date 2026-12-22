

//B1. Ejercicio: programa java que declare cuatro variables enteras A, B, C y D; asignale un 
//valor a cada una. A continuación realiza las instrucciones necesarias para que:
//B tome el valor de C
//C tome el valor de A
//A tome el valor de D
//D tome el valor de B

 
package Actividad_03;

public class B1 {

    public static void main(String[] args) {

        int A = 1;
        int B = 2;
        int C = 3;
        int D = 4;

        int auxA = A;
        int auxB = B;
        int auxC = C;
        int auxD = D;

        B = auxC;
        C = auxA;
        A = auxD;
        D = auxB;

        System.out.println("A = " + A);
        System.out.println("B = " + B);
        System.out.println("C = " + C);
        System.out.println("D = " + D);
    }
}