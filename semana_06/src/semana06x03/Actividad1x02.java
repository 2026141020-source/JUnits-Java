package semana06x03;
import  java.util.Scanner;
public class Actividad1x02 {
	
	public static boolean esLetraMayuscula(char caracter) {
		return (caracter >= 'A' && caracter <= 'Z')
				
				|| caracter == 'Ñ'
				|| caracter == 'À'
				|| caracter == 'È'
				|| caracter == 'Ì'
				|| caracter == 'Ò'
				|| caracter == 'Ù';
	}
	
	public static boolean esLetraMinuscula(char caracter) {
		return (caracter >= 'a' && caracter <= 'z')
				|| caracter == 'ñ'
                || caracter == 'á'
                || caracter == 'é'
                || caracter == 'í'
                || caracter == 'ó'
                || caracter == 'ú';
	}
	
	public static void main(String[]args) {
		
		Scanner teclado = new Scanner(System.in);
		
		System.out.print("¿caracter?");
		char caracter = teclado.next().charAt(0);
		
		if (esLetraMayuscula(caracter)) {
			System.out.println("el caracter " + caracter + "es una letra mayuscula");
		}else if (esLetraMinuscula(caracter)) {
			System.out.println("el caracter es " + caracter + "una letra minuscula");
		}else {
			System.out.println("el caracter ingresado " + caracter + " no es una letra");
		}
		teclado.close();
	}

}
