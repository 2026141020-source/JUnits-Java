//P1. Ejercicio: modifica el siguiente programa para que compile y funcione:
//class suma {
//static int n1 = 50;
//}
//public static void main(String[] args) {
//int n2=30, suma = 0, 3
//suman1 + n2:
//System.out.println("LA SUMA ES: " + suma);
//suma suma+n3.
//System.out.println(suma);



//¿Por qué no funciona?

//El programa original no funciona porque tiene varios errores de sintaxis:
//- Faltan algunos signos ; y =.
//- "suman1 + n2" debe ser "suma = n1 + n2".
//- "suma suma+n3" debe ser "suma = suma + n3".
//- El número 3 debe declararse como la variable n3.
//- El método main debe estar dentro de una clase.
//- Se debe utilizar correctamente System.out.println().

//CODIGO ARRECLADO

package Actividad_03;

public class P1 {

    static int n1 = 50;

    public static void main(String[] args) {

        int n2 = 30, n3 = 3, suma = 0;

        suma = n1 + n2;

        System.out.println("LA SUMA ES: " + suma);

        suma = suma + n3;

        System.out.println(suma);
    }
}