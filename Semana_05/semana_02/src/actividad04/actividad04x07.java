package actividad04;
import java.util.Scanner;

public class actividad04x07 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        double salario;
        double porcentajeEmpresa;
        double aporteEmpresa;

        double aporteTrabajador;
        double porcentajeTrabajador;
        double cuotaFija;

        double totalSAR;
        double pagoMensual;

        char tipoAporte;

        System.out.print("Ingrese el salario: ");
        salario = teclado.nextDouble();

        System.out.print("Ingrese el porcentaje de aporte de la empresa: ");
        porcentajeEmpresa = teclado.nextDouble();

        aporteEmpresa = salario * porcentajeEmpresa / 100;

        System.out.print("Ingrese tipo de aporte (F = fijo, P = porcentaje): ");
        tipoAporte = teclado.next().charAt(0);

        if (tipoAporte == 'F' || tipoAporte == 'f') {

            System.out.print("Ingrese la cuota fija: ");
            cuotaFija = teclado.nextDouble();

            aporteTrabajador = cuotaFija;

        } else {

            System.out.print("Ingrese el porcentaje del trabajador: ");
            porcentajeTrabajador = teclado.nextDouble();

            aporteTrabajador = salario * porcentajeTrabajador / 100;
        }

        totalSAR = aporteEmpresa + aporteTrabajador;

        pagoMensual = salario - aporteTrabajador;

        System.out.println("Total depositado en SAR: $" + totalSAR);
        System.out.println("Pago mensual que recibira: $" + pagoMensual);

        teclado.close();
    }
}