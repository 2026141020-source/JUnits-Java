
package semana05;

public class actividad01 {

    public static double loge() {

        return logeRecursivo(1.0, 1.0, 1.0, 1);
    }

    private static double logeRecursivo(
            double enl, double delta, double fact, int n) {

        enl = enl + delta;

        n++;

        fact = fact * n;

        delta = 1.0 / fact;

        if (enl != enl + delta) {
            return logeRecursivo(enl, delta, fact, n);
        }

        return enl;
    }

    public static void main(String[] args) {

        double resultado = loge();

        System.out.println("Aproximacion de e: " + resultado);
    }
}