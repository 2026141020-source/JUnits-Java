
package semana08tarea;

import java.util.ArrayDeque;
import java.util.Deque;

class Trabajo {
    String nombre;
    int nota;

    Trabajo(String nombre, int nota) {
        this.nombre = nombre;
        this.nota = nota;
    }

    public String toString() {
        return nombre + " - Nota: " + nota;
    }
}

public class pila {

    public static void main(String[] args) {

        Deque<Trabajo> pila = new ArrayDeque<>();

        pila.push(new Trabajo("Juan", 15));
        pila.push(new Trabajo("Maria", 18));
        pila.push(new Trabajo("Pedro", 12));

        System.out.println("PILA DE TRABAJOS:");
        System.out.println(pila);

        System.out.println("Trabajo retirado: " + pila.pop());

        System.out.println("TRABAJOS RESTANTES:");
        System.out.println(pila);
    }
}
