package semana08;
import java.util.Scanner;
import java.util.ArrayList;
public class sem08_pila_ArrayList {
	
	public static void menu() {
		System.out.println("MENU DE OPCIONES PILAS ");
		System.out.println("==== == ========");
		System.out.println("1. agregar elemno de la pila");
		System.out.println("2. eliminar elemento de la pila");
		System.out.println("3. mostrar elemnto de la pila");
		System.out.println("4. Mostrar toda la pila");
		System.out.println("5. Salir");
		System.out.println("Elegir una opcion <1-4>");
	}

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		
		ArrayList<Integer> xPila= new ArrayList<>();
		
		int opc,xelem;
		do {
			menu();
			opc=teclado.nextInt();
			switch(opc) {
			case 1:
				System.out.print("Ingrese Elemento");
				xelem=teclado.nextInt();
				xPila.add(xelem);
				System.out.println(xPila);			
				break;
			case 2:

				 if (xPila.isEmpty()) {
				        System.out.println("no hay datos");
				    } else {
				        xPila.removeFirst();
				        System.out.println(xPila);
				    }
				 break;
			case 3:
				if (!xPila.isEmpty())
					System.out.println(xPila.getFirst());
				else
					System.out.println("La cola esta vacia");
				break;
			case 4:
			    System.out.println(xPila);
			    break;
			    
			    
			default:
				System.out.println(xPila);
				System.out.println("Opción no permitida ");
			}
		}while (opc!=5);
		
		teclado.close();
	}
}
