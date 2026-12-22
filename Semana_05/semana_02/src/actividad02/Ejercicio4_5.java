package actividad02;
public class Ejercicio4_5 {

    public static void main(String[] args) {

        int x = 10;
        int y = 20;
        int auxiliar;

        System.out.println("Antes del intercambio:");
        System.out.println("x = " + x);
        System.out.println("y = " + y);

        auxiliar = x;
        x = y;
        y = auxiliar;

        System.out.println("Después del intercambio:");
        System.out.println("x = " + x);
        System.out.println("y = " + y);
    }
}