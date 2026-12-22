package Actividad03_Colas;


import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class ejercicio05 {

    static class Repartidor {

        String seguridadSocial;
        String nombre;
        int diasTrabajados;
        ArrayList<String> entidades;

        Repartidor(String seguridadSocial, String nombre,
                int diasTrabajados) {

            this.seguridadSocial = seguridadSocial;
            this.nombre = nombre;
            this.diasTrabajados = diasTrabajados;
            this.entidades = new ArrayList<>();
        }
    }

    static class Trabajo {

        String seguridadSocial;
        String entidad;

        Trabajo(String seguridadSocial, String entidad) {
            this.seguridadSocial = seguridadSocial;
            this.entidad = entidad;
        }
    }

    public static Repartidor buscar(
            LinkedList<Repartidor> repartidores, String numero) {

        for (Repartidor repartidor : repartidores) {

            if (repartidor.seguridadSocial.equals(numero)) {
                return repartidor;
            }
        }

        return null;
    }

    public static void actualizar(
            LinkedList<Repartidor> repartidores,
            Queue<Trabajo> cola) {

        while (!cola.isEmpty()) {

            Trabajo trabajo = cola.poll();

            Repartidor repartidor = buscar(
                    repartidores, trabajo.seguridadSocial);

            if (repartidor != null) {
                repartidor.diasTrabajados++;
                repartidor.entidades.add(trabajo.entidad);
            }
        }
    }

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        LinkedList<Repartidor> repartidores = new LinkedList<>();
        Queue<Trabajo> cola = new LinkedList<>();
        HashSet<String> registradosHoy = new HashSet<>();

        System.out.print("Cantidad de repartidores existentes: ");
        int cantidad = Integer.parseInt(teclado.nextLine());

        for (int i = 0; i < cantidad; i++) {

            System.out.println("\nRepartidor " + (i + 1));

            System.out.print("Número de seguridad social: ");
            String numero = teclado.nextLine().trim();

            if (buscar(repartidores, numero) != null) {
                System.out.println("El repartidor ya existe.");
                i--;
                continue;
            }

            System.out.print("Nombre: ");
            String nombre = teclado.nextLine();

            System.out.print("Días trabajados anteriormente: ");
            int dias = Integer.parseInt(teclado.nextLine());

            if (dias < 0) {
                System.out.println("La cantidad de días no es válida.");
                i--;
                continue;
            }

            repartidores.add(new Repartidor(numero, nombre, dias));
        }

        while (true) {

            System.out.print(
                    "\nSeguridad social del trabajador de hoy"
                    + " (FIN para terminar): ");

            String numero = teclado.nextLine().trim();

            if (numero.equalsIgnoreCase("FIN")) {
                break;
            }

            if (buscar(repartidores, numero) == null) {
                System.out.println("El repartidor no existe.");
                continue;
            }

            if (registradosHoy.contains(numero)) {
                System.out.println(
                        "El repartidor ya está registrado para hoy.");
                continue;
            }

            System.out.print("Entidad anunciada: ");
            String entidad = teclado.nextLine();

            cola.offer(new Trabajo(numero, entidad));
            registradosHoy.add(numero);
        }

        actualizar(repartidores, cola);

        System.out.println("\nLISTA ACTUALIZADA");

        for (Repartidor repartidor : repartidores) {

            System.out.println("\nSeguridad social: "
                    + repartidor.seguridadSocial);

            System.out.println("Nombre: " + repartidor.nombre);

            System.out.println("Total de días trabajados: "
                    + repartidor.diasTrabajados);

            System.out.println("Entidades del día: "
                    + repartidor.entidades);
        }

        teclado.close();
    }
}