package semana05;


public class ejercicio06 {

    static double G(int x, int y) {

        if (x < y) {
            return 2.0 * x - y;
        }

        double resultado = G(x - y + 1, y);

        if (resultado == 0) {
            throw new ArithmeticException(
                    "Division entre cero: G no esta definida.");
        }

        return 1.0 / resultado;
    }

    public static void main(String[] args) {

        try {
            System.out.println("G(8,6) = " + G(8, 6));
        } catch (ArithmeticException e) {
            System.out.println("G(8,6) no esta definida.");
        }

        System.out.println("G(100,10) = " + G(100, 10));
    }
}
