package semana05;

public class ejercicio08 {

	public static long f(int n) {
		
		if (n==0 || n ==1) {
			return 1;
		} else if (n%2 ==0) {
			return 2 +f(n-1);
		}else {
			return 3 + f(n -2);
		}
	}
 public static void main (String[]args) {
	 long resultado =f(8);
	 
	 System.out.println("f(8) = " + resultado);
 }
}
