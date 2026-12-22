package semana06x03;
import java.util.Scanner;
public class Actividad1x01 {
	
	public static boolean esNumeroArabigo(char caracter) {
		return caracter >= '0' && caracter <='9';
	}
	
	public static void main(String[]args) {
		
		Scanner teclado = new Scanner(System.in);
		
		System.out.print("¿Ingresa el Carcter? ");
		char caracter = teclado.next().charAt(0);
		
		if (esNumeroArabigo(caracter)) {
			System.out.println("El caracter "  +  caracter  +  " es arabigo. ");
		}else {
			System.out.println("EL caracter ingresado " + caracter + "no es un numero arabigo");
		}
		
		teclado.close();
	}

}
