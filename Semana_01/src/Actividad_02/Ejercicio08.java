package Actividad_02;

public class Ejercicio08 {

    public static void main(String[] args) {

        byte operando1;
        byte operando2;
        byte resultado;

        operando1 = 43;
        operando2 = 119;

        resultado = (byte) (operando1 & operando2);

        System.out.println("PONER UN BIT A 0");
        System.out.println("resultado: " + resultado);
    }
}