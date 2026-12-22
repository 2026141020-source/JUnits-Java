/*P2. Ejercicio: ¿Por qué no compila el siguiente programa? Modificalo para hacer que funcione:
class suma {
public static void main(String rgs) {
int n150, n2=30, boolean suma = 0;
suma=ni+n2:
System out printin("LA SUMA ES:” suma);
*/

//RESPUESTA

/*
¿Por qué no compila?

El programa original tiene varios errores:

1. "String args" debe ser "String[] args".
2. "int n150" debe ser "int n1 = 50".
3. No se puede declarar "boolean suma = 0", porque suma es un número entero.
4. "ni" debe ser "n1".
5. Se debe utilizar ";" al finalizar las instrucciones.
6. "System out printin" debe ser "System.out.println".
7. Faltan signos + para unir el texto con la variable suma.

Después de corregir estos errores, el programa compila y muestra la suma correctamente.
*/

//CODIGO MODIFICADO

package Actividad_03;

public class P2 {

    public static void main(String[] args) {

        int n1 = 50, n2 = 30, suma = 0;

        suma = n1 + n2;

        System.out.println("LA SUMA ES: " + suma);
    }
}