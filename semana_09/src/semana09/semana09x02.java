package semana09;

import java.util.HashSet;
import java.util.Set;

public class semana09x02 {
    public static void main(String[] args) {
        Set<Integer> numerosUnicos = new HashSet<>();

       
        numerosUnicos.add(10);
        numerosUnicos.add(20);
        numerosUnicos.add(10); 
        numerosUnicos.add(30);
        numerosUnicos.add(40);
        numerosUnicos.add(10);
        numerosUnicos.add(20);
        numerosUnicos.add(10);

        
        System.out.println("¿Contiene al 10?: " + numerosUnicos.contains(10)); // true

       
        System.out.println("Numeros registrados: " + numerosUnicos);
    }
}