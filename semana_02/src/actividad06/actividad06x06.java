package actividad06;

import java.util.Scanner;

public class actividad06x06 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        double precio;
        double descuento;

        double totalCat1 = 0;
        double totalCat2 = 0;
        double totalCat3 = 0;
        double totalCat4 = 0;
        double totalCat5 = 0;

        int edad;

        String continuar = "S";

        System.out.print("Ingrese el precio del asiento: ");
        precio = teclado.nextDouble();

        while (continuar.equalsIgnoreCase("S")) {

            System.out.print("\nIngrese la edad del cliente: ");
            edad = teclado.nextInt();

            if (edad < 5) {

                System.out.println(
                        "El cliente no puede ingresar al teatro.");

            } else {

                if (edad <= 14) {

                    descuento = precio * 0.35;
                    totalCat1 = totalCat1 + descuento;

                } else {

                    if (edad <= 19) {

                        descuento = precio * 0.25;
                        totalCat2 = totalCat2 + descuento;

                    } else {

                        if (edad <= 45) {

                            descuento = precio * 0.10;
                            totalCat3 = totalCat3 + descuento;

                        } else {

                            if (edad <= 65) {

                                descuento = precio * 0.25;
                                totalCat4 = totalCat4 + descuento;

                            } else {

                                descuento = precio * 0.35;
                                totalCat5 = totalCat5 + descuento;
                            }
                        }
                    }
                }
            }

            System.out.print("¿Desea registrar otro cliente? S/N: ");
            continuar = teclado.next();
        }

        System.out.println("\n======================================");
        System.out.println("DINERO QUE EL TEATRO DEJA DE PERCIBIR");
        System.out.println("======================================");

        System.out.println("Categoria 1: " + totalCat1);
        System.out.println("Categoria 2: " + totalCat2);
        System.out.println("Categoria 3: " + totalCat3);
        System.out.println("Categoria 4: " + totalCat4);
        System.out.println("Categoria 5: " + totalCat5);

        teclado.close();
    }
}