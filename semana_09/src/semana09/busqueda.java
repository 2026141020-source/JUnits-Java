package semana09;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class busqueda {

    String texto;
    String url;
    String tipoFichero;

    public busqueda(String texto, String url, String tipoFichero) {
        this.texto = texto;
        this.url = url;
        this.tipoFichero = tipoFichero;
    }

    public String toString() {
        return texto + " - " + url + " - " + tipoFichero;
    }

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        Deque<busqueda> pila = new ArrayDeque<>();

        int opcion;

        do {
            System.out.println("\n=== BUSQUEDAS EN INTERNET ===");
            System.out.println("1. Registrar busqueda");
            System.out.println("2. Retirar ultima busqueda");
            System.out.println("3. Ver ultima busqueda");
            System.out.println("4. Mostrar pila");
            System.out.println("5. Salir");
            System.out.print("Seleccione: ");

            opcion = Integer.parseInt(teclado.nextLine());

            switch (opcion) {

                case 1:
                    System.out.print("Texto de busqueda: ");
                    String texto = teclado.nextLine();

                    System.out.print("URL: ");
                    String url = teclado.nextLine();

                    System.out.print("Tipo de fichero: ");
                    String tipoFichero = teclado.nextLine();

                    busqueda nueva =
                            new busqueda(texto, url, tipoFichero);

                    pila.push(nueva);

                    System.out.println("Busqueda registrada.");
                    break;

                case 2:
                    if (!pila.isEmpty()) {

                        busqueda retirada = pila.pop();

                        System.out.println("Busqueda retirada: " + retirada);

                    } else {
                        System.out.println("La pila esta vacia.");
                    }
                    break;

                case 3:
                    if (!pila.isEmpty()) {
                        System.out.println("Ultima busqueda: " + pila.peek());
                    } else {
                        System.out.println("Pila vacia.");
                    }
                    break;

                case 4:
                    if (!pila.isEmpty()) {

                        System.out.println("HISTORIAL DE BUSQUEDAS");

                        for (busqueda b : pila) {
                            System.out.println(b);
                        }

                    } else {
                        System.out.println("No hay busquedas.");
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