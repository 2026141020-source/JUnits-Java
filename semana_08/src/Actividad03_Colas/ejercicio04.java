package Actividad03_Colas;


import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class ejercicio04 {

    static class Numero {

        boolean negativo;
        Queue<Integer> digitos = new LinkedList<>();
    }

    public static Deque<Integer> crearPila(String texto) {

        Deque<Integer> pila = new ArrayDeque<>();

        for (int i = 0; i < texto.length(); i++) {
            pila.push(texto.charAt(i) - '0');
        }

        return pila;
    }

    public static Numero leerNumero(String texto) {

        texto = texto.trim();

        if (!texto.matches("[+-]?[0-9]+")) {
            throw new IllegalArgumentException(
                    "Número inválido: " + texto);
        }

        Numero numero = new Numero();
        numero.negativo = texto.startsWith("-");

        if (texto.startsWith("-") || texto.startsWith("+")) {
            texto = texto.substring(1);
        }

        texto = texto.replaceFirst("^0+(?!$)", "");

        Deque<Integer> pila = crearPila(texto);

        while (!pila.isEmpty()) {
            numero.digitos.offer(pila.pop());
        }

        if (texto.equals("0")) {
            numero.negativo = false;
        }

        return numero;
    }

    public static String magnitud(Numero numero) {

        StringBuilder texto = new StringBuilder();

        for (int digito : numero.digitos) {
            texto.append(digito);
        }

        return texto.reverse().toString();
    }

    public static Numero sumar(Numero primero, Numero segundo) {

        Numero resultado = new Numero();

        if (primero.negativo == segundo.negativo) {

            resultado.negativo = primero.negativo;
            int acarreo = 0;

            while (!primero.digitos.isEmpty()
                    || !segundo.digitos.isEmpty()
                    || acarreo != 0) {

                int a = primero.digitos.isEmpty()
                        ? 0 : primero.digitos.poll();

                int b = segundo.digitos.isEmpty()
                        ? 0 : segundo.digitos.poll();

                int suma = a + b + acarreo;

                resultado.digitos.offer(suma % 10);
                acarreo = suma / 10;
            }

        } else {

            String a = magnitud(primero);
            String b = magnitud(segundo);

            int comparacion = Integer.compare(a.length(), b.length());

            if (comparacion == 0) {
                comparacion = a.compareTo(b);
            }

            if (comparacion == 0) {
                return leerNumero("0");
            }

            Numero mayor = comparacion > 0 ? primero : segundo;
            Numero menor = comparacion > 0 ? segundo : primero;

            resultado.negativo = mayor.negativo;
            int prestamo = 0;

            while (!mayor.digitos.isEmpty()) {

                int x = mayor.digitos.poll();

                int y = menor.digitos.isEmpty()
                        ? 0 : menor.digitos.poll();

                int diferencia = x - y - prestamo;

                if (diferencia < 0) {
                    diferencia += 10;
                    prestamo = 1;
                } else {
                    prestamo = 0;
                }

                resultado.digitos.offer(diferencia);
            }
        }

        String texto = magnitud(resultado);

        if (resultado.negativo) {
            texto = "-" + texto;
        }

        return leerNumero(texto);
    }

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.print("Ingrese la ruta del archivo: ");
        String ruta = teclado.nextLine();

        try (BufferedReader archivo =
                new BufferedReader(new FileReader(ruta))) {

            Numero total = leerNumero("0");
            String linea;

            while ((linea = archivo.readLine()) != null) {

                if (!linea.trim().isEmpty()) {
                    Numero siguiente = leerNumero(linea);
                    total = sumar(total, siguiente);
                }
            }

            String resultado = magnitud(total);

            if (total.negativo) {
                resultado = "-" + resultado;
            }

            System.out.println("La suma es: " + resultado);

        } catch (IOException e) {

            System.out.println("No se pudo leer el archivo: "
                    + e.getMessage());

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        teclado.close();
    }
}