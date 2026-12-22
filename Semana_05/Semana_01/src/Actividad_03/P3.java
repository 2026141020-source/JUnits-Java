/*P3. Ejercicio: el siguiente programa tiene 3 fallos, averigua cuáles son y modifica el programa para que funcione.
class cuadrado (
}
public static void main(String[] args) (
int numero-2;
cuad= numero * número;
System.out.println("EL CUADRADO DE NUMERO ES:"
cuad);
}*/

//RRESPUESTA

/*
1. Se utilizaron paréntesis ( ) en lugar de llaves { }.

2. Se escribió numero-2 en lugar de numero = 2.

3. La variable cuad no fue declarada antes de utilizarla.
*/

//CODIGO MODIFICADO

package Actividad_03;

public class P3 {

    public static void main(String[] args) {

        int numero = 2;
        int cuad = numero * numero;

        System.out.println("EL CUADRADO DE NUMERO ES: " + cuad);
    }
}
