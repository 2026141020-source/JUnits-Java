package Ejercicio05;
import java.util.Scanner;
public class recursividadfactorial1 {
	
public static long factorial (int n) {
	
	if (n==0 || n == 1) {
		return 1;
	}
	return n*factorial(n-1);
	
}
public static void main (String[]args) {
	Scanner teclado = new Scanner(System.in);
	
	int numero;
	long resultado;
	
	System.out.print("ingrese un numero: ");
	numero = teclado.nextInt();
	
	resultado = factorial(numero);
	
	System.out.println("el factorial de " + numero + "es:" + resultado);
	
	teclado.close();
}
	}

