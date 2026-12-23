package semana16;

public class principal {

	public static void main(String[] args) {
		prosesador xp = new prosesador();
		
		calculadorafacturacion xf = new calculadorafacturacion();
		
		
		
		double resultado;
		
		resultado = xp.p(100, 2, true);
		
		System.out.println(resultado);
		
		resultado = xf.calcularTotalFactura(100, 2, true);
		System.out.println(resultado);

	}

}
