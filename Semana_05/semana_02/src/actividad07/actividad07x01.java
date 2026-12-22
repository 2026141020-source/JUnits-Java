package actividad07;
import java.util.Scanner;

public class actividad07x01{

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int n;
        int vendedor = 1;

        double sueldoBase;
        double venta1;
        double venta2;
        double venta3;
        double totalVentas;
        double comision;
        double totalSemanal;

        System.out.print("Ingrese cantidad de vendedores: ");
        n = teclado.nextInt();

        while (vendedor <= n) {

            System.out.println("\n==============================");
            System.out.println("VENDEDOR " + vendedor);
            System.out.println("==============================");

            System.out.print("Ingrese sueldo base: ");
            sueldoBase = teclado.nextDouble();

            System.out.print("Ingrese venta 1: ");
            venta1 = teclado.nextDouble();

            System.out.print("Ingrese venta 2: ");
            venta2 = teclado.nextDouble();

            System.out.print("Ingrese venta 3: ");
            venta3 = teclado.nextDouble();

            totalVentas = venta1 + venta2 + venta3;

            comision = totalVentas * 0.10;

            totalSemanal = sueldoBase + comision;

            System.out.println("\nTotal de ventas: " + totalVentas);
            System.out.println("Comision: " + comision);
            System.out.println("Total semanal: " + totalSemanal);

            vendedor++;
        }

        teclado.close();
    }
}