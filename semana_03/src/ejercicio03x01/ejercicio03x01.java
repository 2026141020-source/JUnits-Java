package ejercicio03x01;
import java.util.Scanner;

public class ejercicio03x01 {
	public static int mayorvalor(int x, int z) {
		if(x>z)
			return x;
		else
			return z;
	}
	public static int valorabsoluto(int n) {
		if (n<0)
			return n*(-1);
		else
			return n;
	}
	public static int factorial(int n) {
		int f=1;
		for(int i=1;i<=n;i++)
			f=f*i;
		return f;
	}

	public static void main(String[] args) {
		Scanner teclado=new Scanner(System.in);
		int a,b,m,f;
		System.out.print("Ingrese dos valores ");
		a=teclado.nextInt();
		b=teclado.nextInt();
		m=mayorvalor(a,b);
		System.out.println(m);
		m=valorabsoluto(m);
		System.out.println(m);
		f=factorial(m);
		System.out.println(f);
		
		teclado.close();
	}
}
