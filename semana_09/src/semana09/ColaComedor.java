package semana09;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class ColaComedor {

    String dia;
    String entrada;
    String segundo;
    String postre;
    String liquido;

    public ColaComedor(String dia, String entrada, String segundo,  String postre, String liquido) {
        this.dia = dia;
        this.entrada = entrada;
        this.segundo = segundo;
        this.postre = postre;
        this.liquido = liquido;
    }

    public String toString() {
        return "Dia: " + dia + "Entrada: " + entrada + "Segundo: " + segundo +"Postre: " + postre + "Liquido: " + liquido;
    }

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        Queue<ColaComedor> cola = new LinkedList<>();

        int opcion;

        do {
            System.out.println("COLA DE COMIDAS");
            System.out.println("1. Registrar comida");
            System.out.println("2. Retirar comida");
            System.out.println("3. Ver siguiente comida");
            System.out.println("4. Mostrar cola");
            System.out.println("5. Salir");
            System.out.print("Opcion: ");

            opcion = Integer.parseInt(teclado.nextLine());

            switch (opcion) {

                case 1:
                    System.out.print("Dia: ");
                    String dia = teclado.nextLine();

                    System.out.print("Entrada: ");
                    String entrada = teclado.nextLine();

                    System.out.print("Segundo: ");
                    String segundo = teclado.nextLine();

                    System.out.print("Postre: ");
                    String postre = teclado.nextLine();

                    System.out.print("Liquido: ");
                    String liquido = teclado.nextLine();

                    ColaComedor nueva = new ColaComedor(
                            dia, entrada, segundo, postre, liquido);

                    cola.offer(nueva);

                    System.out.println("Comida registrada.");
                    break;

                case 2:
                    if (!cola.isEmpty()) {
                        ColaComedor retirada = cola.poll();
                        System.out.println("Comida retirada: " + retirada);
                    } else {
                        System.out.println("Cola vacia.");
                    }
                    break;

                case 3:
                    if (!cola.isEmpty()) {
                        System.out.println("Siguiente comida: " + cola.peek());
                    } else {
                        System.out.println("Cola vacia.");
                    }
                    break;

                case 4:
                    if (!cola.isEmpty()) {
                        for (ColaComedor c : cola) {
                            System.out.println(c);
                        }
                    } else {
                        System.out.println("No hay comidas registradas.");
                    }
                    break;

                case 5:
                    System.out.println("Programa finalizado.");
                    break;

                default:
                    System.out.println("Opcion incorrecta.");
            }

        } while (opcion != 5);

        teclado.close();
    }
}