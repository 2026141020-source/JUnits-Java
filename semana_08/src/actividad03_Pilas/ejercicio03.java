package actividad03_Pilas;



import java.util.ArrayList;
import java.util.Scanner;

public class ejercicio03 {

    public static boolean verificar(String expresion) {

        ArrayList<Character> pila = new ArrayList<>();

        for (int i = 0; i < expresion.length(); i++) {

            char signo = expresion.charAt(i);

            if (signo == '(' || signo == '[' || signo == '{') {

                pila.add(signo);

            } else if (signo == ')' || signo == ']'
                    || signo == '}') {

                if (pila.isEmpty()) {
                    return false;
                }

                char apertura = pila.remove(pila.size() - 1);

                if ((signo == ')' && apertura != '(')
                        || (signo == ']' && apertura != '[')
                        || (signo == '}' && apertura != '{')) {

                    return false;
                }
            }
        }

        return pila.isEmpty();
    }

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.print("Ingrese una expresión: ");
        String expresion = teclado.nextLine();

        if (verificar(expresion)) {
            System.out.println("Los signos están equilibrados.");
        } else {
            System.out.println("Los signos no están equilibrados.");
        }

        teclado.close();
    }
}