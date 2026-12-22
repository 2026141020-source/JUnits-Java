package actividad05;

import java.util.Scanner;

public class actividad05x07 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int edadMeses;
        double hemoglobina;
        double limite;
        String sexo;
        String resultado;

        System.out.print("Ingrese la edad en meses: ");
        edadMeses = teclado.nextInt();

        System.out.print("Ingrese el nivel de hemoglobina: ");
        hemoglobina = teclado.nextDouble();

        teclado.nextLine();

        System.out.print("Ingrese el sexo (Mujer/Hombre): ");
        sexo = teclado.nextLine();

        if (edadMeses <= 1) {
            limite = 13;
        } else {
            if (edadMeses <= 6) {
                limite = 10;
            } else {
                if (edadMeses <= 12) {
                    limite = 11;
                } else {
                    if (edadMeses <= 60) {
                        limite = 11.5;
                    } else {
                        if (edadMeses <= 120) {
                            limite = 12.6;
                        } else {
                            if (edadMeses <= 180) {
                                limite = 13;
                            } else {
                                if (sexo.equalsIgnoreCase("Mujer")) {
                                    limite = 12;
                                } else {
                                    limite = 14;
                                }
                            }
                        }
                    }
                }
            }
        }

        if (hemoglobina < limite) {
            resultado = "POSITIVO";
        } else {
            resultado = "NEGATIVO";
        }

        System.out.println("Resultado: " + resultado);

        teclado.close();
    }
}