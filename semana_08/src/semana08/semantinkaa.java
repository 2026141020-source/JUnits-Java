
package semana08;

import java.util.Random;
import java.util.HashSet;

public class semantinkaa{

    public static void main(String[] args) {

        Random azar = new Random();
        HashSet<Integer> numeros = new HashSet<>();

        while (numeros.size() < 6) {
            numeros.add(azar.nextInt(50) + 1);
        }

        System.out.println("RESULTADO DE LA TINKA:");
        System.out.println(numeros);
        
        
    }
}
