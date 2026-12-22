package actividad04;
import java.util.Scanner;

public class actividad04x03 {
	public static void main(String[]args) {
		Scanner teclado = new Scanner(System.in);
		
		char sexo;
		int edad;
		double pulsaciones;
		
		System.out.print("ingrese el sexo (F/M) ");
		sexo = teclado.next().charAt(0);
		
		System.out.print("ingrese su edad: ");
		edad = teclado.nextInt();
		
		if (sexo == 'F'|| sexo == 'f') {
			pulsaciones = (220-edad)/10.00;
		} else {
			pulsaciones = (210-edad)/10.00;
		}
		
		System.out.println("numero de puñsaciones por cada 10 segundos: " + pulsaciones);
		
		teclado.close();
 	}

}
