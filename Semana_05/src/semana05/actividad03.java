package semana05;

public class actividad03 {
	
	public static long f(int n) {
		
		if (n==0 || n == 1) {
			return 1;
			
		}
		return 3 * f(n-2) + 2*f(n-1);
	}
public static void main(String[] args) {
	System.out.println("f(5) = " + f(5));
}
}
