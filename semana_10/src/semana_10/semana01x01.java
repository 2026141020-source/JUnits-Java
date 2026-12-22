
package semana_10;

import java.util.Arrays;
import java.util.Random;

public class semana01x01 {

    public static int busquedalinial(int[] xb, int valor) {
    	
    	int x= -1;

        for (int i = 0; i < xb.length; i++) {

            if (xb[i] == valor) {
            	System.out.println("Encontrado en [" + i + "]");
            	
            	x=i;
            	
                
            }
        }
        if (x==-1)
        	
        	System.out.println("No encontrado");

        return x;
    }

    public static void main(String[] args) {

        int[] xvector = new int[10];

        Random rdx = new Random();

        for (int i = 0; i < 10; i++) {
            xvector[i] = rdx.nextInt(9);
        }

       
        System.out.println(Arrays.toString(xvector));

        int[] xa = {5,8,-5,5,14,19,5,25,5,1       };

        System.out.println(Arrays.toString(xa));

        int x;

        x = busquedalinial(xvector, 1);
        x = busquedalinial(xa, 21);

        if (x != -1) {
            System.out.println("Encontrado en [" + x + "]");
        } else {
            System.out.println("No encontrado");
        }
    }
}
