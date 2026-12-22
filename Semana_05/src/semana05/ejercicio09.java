package semana05;

public class ejercicio09 {
	
	public static int f(int n ) {
		
		if (n==0) {
			return 1;
		}else if (n==1) {
			return 2;
		}else {
			return 2 * f(n-2) + f(n-1);
			
		}
	}
	public static void main(String[]args) {
		System.out.println("f(7)= " + f(7));
	}

}
