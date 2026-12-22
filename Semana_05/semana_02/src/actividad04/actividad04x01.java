package actividad04;
import java.util.Scanner;

public class actividad04x01 {
	public static void main(String[]args) {
		Scanner teclado = new Scanner(System.in);
		
		int cantidad;
		double presio;
		double total;
		
		System.out.print("Ingrese la cantidad de llantas");
		cantidad = teclado.nextInt();
		
		if(cantidad < 5) {
			presio = 800;
		} else {
			presio = 700;
		
		}
		 
	   total = cantidad*presio;
	   
	   System.out.println("presio por llanta: $" +presio);
	   System.out.println("total a pagar: $" +total);
	   
	   teclado.close();
		
	}
	

}
