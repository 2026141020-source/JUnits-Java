
package semana08tarea;

import java.util.LinkedList;
import java.util.Queue;

class Persona {
    String nombre;
    double monto;

    Persona(String nombre, double monto) {
        this.nombre = nombre;
        this.monto = monto;
    }

    public String toString() {
        return nombre + " - S/ " + monto;
    }
}

public class cola {

    public static void main(String[] args) {

        Queue<Persona> cola = new LinkedList<>();

        cola.offer(new Persona("Juan", 100));
        cola.offer(new Persona("Maria", 200));
        cola.offer(new Persona("Pedro", 150));

        System.out.println("COLA DEL BANCO:");
        System.out.println(cola);

        System.out.println("Atendido: " + cola.poll());

        System.out.println("PERSONAS EN ESPERA:");
        System.out.println(cola);
    }
}
