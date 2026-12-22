package semana08;
import java.util.ArrayDeque;
import java.util.Deque;
public class semana08_pila_degue {

	public static void main(String[] args) {
		Deque<String> xpila = new ArrayDeque<>();
		xpila.push("juan - 15");
		xpila.push("maria - 18");
		xpila.push("pedro  - 14");
		
		System.out.println(" estudiantes  y notas ");
		
		System.out.println(xpila);
		
		xpila.pop();
		xpila.push("Quinto soto - 14");
		xpila.peek();
		System.out.println(xpila);
	}

}
