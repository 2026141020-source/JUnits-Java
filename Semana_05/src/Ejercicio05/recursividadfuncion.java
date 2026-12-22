package Ejercicio05;

public class recursividadfuncion {
	
	public static int factorial(int n){
		
		if (n==0 || n==1) {
			return 1;
			
		}
		
		return n*factorial(n-1);
			
	}
	public static void main(String[]args) {
		int resultado = factorial(5);
		
		System.out.println("el factorial de 5 es:" + resultado);
	}
       
}
