/*P5. Ejercicio: realiza un programa que calcule la longitud de una circunferencia de radio 3 metros y muestre el resultado por pantalla.

*/

//CODIGO FUNCIONANDO

package Actividad_03;

public class P5 {

    public static void main(String[] args) {

        double radio = 3;
        double longitud = 2 * Math.PI * radio;

        System.out.println("La longitud de la circunferencia es: " + longitud + " metros");
    }
}