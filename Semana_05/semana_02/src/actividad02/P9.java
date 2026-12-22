package actividad02;

import java.util.Scanner;

public class P9 {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int numero;
        String resultado;

        System.out.print("Ingrese un numero: ");
        numero = entrada.nextInt();

        resultado = (numero > 0) ? "Positivo"
                   : (numero == 0) ? "Igual a cero"
                   : "Negativo";

        System.out.println("El numero es: " + resultado);

        entrada.close();
    }
}