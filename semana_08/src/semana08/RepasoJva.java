package semana08;
import java.util.LinkedList;
import java.util.Queue;

class Usuario {
    String nombre;
    double monto;
    public Usuario(String nombre, double monto) {
        this.nombre = nombre;
        this.monto = monto;
    }
   
 
    public String toString() {
    	return "nombre=" + nombre + " monto=" + monto + " ";
    }   
}
public class RepasoJva {
	public static void main(String[] args) {
		Queue<Usuario> xCola=new LinkedList<>();
		xCola.offer(new Usuario("1.Juana", 150.5));
		xCola.offer(new Usuario("2.Javier", 100.4));
		xCola.offer(new Usuario("3.Maria", 120.0));
		System.out.println(xCola);
		xCola.poll();
		System.out.println(xCola);
		
	}
}