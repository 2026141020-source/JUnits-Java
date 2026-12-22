package Actividad03_Colas;


import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class ejercicio03 {

    static class Cliente {

        int numero;
        int carrito;

        Cliente(int numero) {
            this.numero = numero;
        }

        public String toString() {
            return "Cliente " + numero + " (carrito " + carrito + ")";
        }
    }

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        Queue<Integer> carritos = new LinkedList<>();
        Queue<Cliente> espera = new LinkedList<>();
        ArrayList<Cliente> comprando = new ArrayList<>();
        ArrayList<Queue<Cliente>> cajas = new ArrayList<>();

        for (int i = 1; i <= 25; i++) {
            carritos.offer(i);
        }

        for (int i = 0; i < 3; i++) {
            cajas.add(new LinkedList<>());
        }

        int siguienteCliente = 1;
        int opcion;

        do {

            System.out.println("\n1. Llegada de un cliente");
            System.out.println("2. Cliente termina de comprar");
            System.out.println("3. Atender una caja");
            System.out.println("4. Mostrar estado");
            System.out.println("5. Terminar simulación");
            System.out.print("Seleccione una opción: ");
            opcion = teclado.nextInt();

            switch (opcion) {

                case 1: {

                    Cliente cliente = new Cliente(siguienteCliente++);

                    if (carritos.isEmpty()) {

                        espera.offer(cliente);

                        System.out.println("Cliente " + cliente.numero
                                + " espera un carrito.");

                    } else {

                        cliente.carrito = carritos.poll();
                        comprando.add(cliente);

                        System.out.println(cliente + " comienza a comprar.");
                    }

                    break;
                }

                case 2: {

                    System.out.print("Número del cliente: ");
                    int numero = teclado.nextInt();

                    Cliente cliente = null;

                    for (Cliente actual : comprando) {
                        if (actual.numero == numero) {
                            cliente = actual;
                            break;
                        }
                    }

                    if (cliente == null) {

                        System.out.println("El cliente no está comprando.");

                    } else {

                        int menor = 0;

                        for (int i = 1; i < cajas.size(); i++) {
                            if (cajas.get(i).size()
                                    < cajas.get(menor).size()) {
                                menor = i;
                            }
                        }

                        comprando.remove(cliente);
                        cajas.get(menor).offer(cliente);

                        System.out.println("Cliente " + cliente.numero
                                + " pasa a la caja " + (menor + 1) + ".");
                    }

                    break;
                }

                case 3: {

                    System.out.print("Número de caja (1-3): ");
                    int numeroCaja = teclado.nextInt();

                    if (numeroCaja < 1 || numeroCaja > 3) {

                        System.out.println("Caja inválida.");

                    } else {

                        Queue<Cliente> caja = cajas.get(numeroCaja - 1);

                        if (caja.isEmpty()) {

                            System.out.println("La caja está vacía.");

                        } else {

                            Cliente cliente = caja.poll();
                            carritos.offer(cliente.carrito);

                            System.out.println("Cliente " + cliente.numero
                                    + " pagó y devolvió el carrito "
                                    + cliente.carrito + ".");

                            if (!espera.isEmpty()) {

                                Cliente siguiente = espera.poll();
                                siguiente.carrito = carritos.poll();
                                comprando.add(siguiente);

                                System.out.println(siguiente
                                        + " comienza a comprar.");
                            }
                        }
                    }

                    break;
                }

                case 4: {

                    System.out.println("Carritos disponibles: "
                            + carritos.size());

                    System.out.println("Clientes esperando carrito: "
                            + espera.size());

                    System.out.println("Clientes comprando: " + comprando);

                    for (int i = 0; i < cajas.size(); i++) {
                        System.out.println("Caja " + (i + 1)
                                + ": " + cajas.get(i));
                    }

                    break;
                }

                case 5:
                    System.out.println("Simulación terminada.");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 5);

        teclado.close();
    }
}