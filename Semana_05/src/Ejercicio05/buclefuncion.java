package Ejercicio05;

public class buclefuncion {
	
	public static int factorial(int n) {
		
		int resultado = 1;
		
		for (int i = 1 ; i <= n ; i ++) {
			resultado = resultado*i;
		}
		return resultado;
	}

	public static void main(String[] args) {
    int resultado = factorial(5);
    
    System.out.println("el factorial de 5 es: " + resultado);
	}

}
