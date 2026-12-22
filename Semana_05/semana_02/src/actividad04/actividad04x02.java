package actividad04;
import java.util.Scanner;
public class actividad04x02 {
	public static void main(String[]args) {
		Scanner teclado = new Scanner (System.in);
		
		int numero;
		double totalCompra;
		double porcentaje;
		double descuento;
		
		System.out.print("ingrese en numero desconocido: ");
		numero = teclado. nextInt();
		
		System.out.print("Ingrese el total de la compra: ");
		totalCompra = teclado.nextDouble();
		
		if (numero < 50) {
			porcentaje = 0.15;
		} else {
			porcentaje = 0.20;
		}
		 
		descuento = totalCompra*porcentaje;
		
		System.out.println("el dinero descontadoes: $" + descuento);
		
		teclado.close();
	}

}
