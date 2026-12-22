package semana07x02;
import java.util.Scanner;
import java.util.ArrayList;
public class ejercicio07x7 {
	public static void menu() {
		System.out.println("MENU DE OPCIONES");
		System.out.println("==== == ========");
		System.out.println("1. Insertar elemento al inicio de la lista");
		System.out.println("2. Insertar elemento al final de la lista");
		System.out.println("3. Insertar elemento en una posicion de la lista");
		System.out.println("4. Mostrar todos los elementos");
		System.out.println("5. Buscar un elemento");
		System.out.println("6. Salir");
		System.out.println("Elegir una opcion <1-4>");
	}
	public static void main(String[] args) {
		Scanner teclado=new Scanner(System.in);
		ArrayList<Integer> xA=new ArrayList<>();
		int opc,elem,pos;
		do {
			menu();
			opc=teclado.nextInt();
			switch(opc) {
			case 1:
				System.out.print("Ingrese Elemento entero ");
				elem=teclado.nextInt();
				xA.addFirst(elem);
				System.out.println(xA);			
				break;
			case 2:
				System.out.print("Ingrese Elemento entero ");
				elem=teclado.nextInt();
				xA.addLast(elem);
				System.out.println(xA);			
				break;
			case 3:
				System.out.print("Ingrese Elemento entero ");
				elem=teclado.nextInt();
				System.out.print("Ingrese la posición donde insertar ");
				pos=teclado.nextInt();
				xA.add(pos,elem);
				System.out.println(xA);			
				break;
				
			case 4:
			    System.out.println("Elementos de la lista: " + xA);
			    break;
			    
			    
			default:
				System.out.println("Opcion no valilda");
				break;				
			}
		}while(opc!=4);
		
		teclado.close();
	}
}