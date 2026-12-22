package semana08;
import java.util.Scanner;
import java.util.ArrayList;
public class sem08_cola_ArrayList {public static void menu() {
	System.out.println("MENU DE OPCIONES COLAS ");
	System.out.println("==== == ========");
	System.out.println("1. agregar elemno de la cola");
	System.out.println("2. eliminar elemento de la cola");
	System.out.println("3. mostrar elemnto de la cola");
	System.out.println("4. Mostrar toda la cola");
	System.out.println("5. Salir");
	System.out.println("Elegir una opcion <1-4>");
}

public static void main(String[] args) {
	
	Scanner teclado = new Scanner(System.in);
	
	ArrayList<Integer> xcola= new ArrayList<>();
	
	int opc,xelem;
	do {
		menu();
		opc=teclado.nextInt();
		switch(opc) {
		case 1:
			System.out.print("Ingrese Elemento");
			xelem=teclado.nextInt();
			xcola.add(xelem);
			System.out.println(xcola);			
			break;
		case 2:
		    if (xcola.isEmpty()) {
		        System.out.println("no hay datos");
		    } else {
		        xcola.removeFirst();
		        System.out.println(xcola);
		    }
		    break;
		case 3:
			
			if (!xcola.isEmpty())
			System.out.println( xcola.getFirst());
			else
				System.out.println("la cola esta basilla");
			break;
		case 4:
		    System.out.println(xcola);
		    break;
		    
		    
		default:
			System.out.println(xcola);
			System.out.println("Opción no permitida ");
		}
	}while (opc!=5);
	
	teclado.close();
}
}
