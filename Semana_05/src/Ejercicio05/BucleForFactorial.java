package Ejercicio05;

import java.util.Scanner;

public class BucleForFactorial {
	
	public static long factorial(int n) {
		
		long resultado = 1;
		
		for (int i =1; i <= n; i++) {
			
			resultado = resultado*i;
		}
		
		return resultado;
	}
	
	public static void main(String[] args) {
		
		Scanner teclado = new Scanner (System.in);
		
		int numero;
		
		long resultado;
		
		System.out.print("ingrese un numero: ");
		numero = teclado.nextInt();
		
		resultado = factorial(numero);
		
		System.out.println("El factorial de " + numero + "es:" + resultado);
		
		teclado.close();
	
	}

}
