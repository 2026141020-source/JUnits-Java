package semana09;

import java.util.HashMap;
import java.util.Map;

public class semana09x03{
    public static void main(String[] args) {

        Map<String, Integer> edades = new HashMap<>();

       
        edades.put("Ana", 20);
        edades.put("Carlos", 22);
        edades.put("Juan", 19);
        edades.put("Maria", 21);

       
        System.out.println("Edad de Ana: " + edades.get("Ana"));

        
        System.out.println("¿Existe Carlos?: " + edades.containsKey("Carlos"));

        
        System.out.println("Nombres y edades: " + edades);
    }
}