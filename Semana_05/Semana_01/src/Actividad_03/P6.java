
//P6. Ejercicio: realiza un programa que calcule el área de una circunferencia de radio 5,2 cm y muestre el resultado por pantalla.

// CODIGO FUNCIONANDO 

package Actividad_03;

public class P6 {

    public static void main(String[] args) {

        double radio = 5.2;
        double area = Math.PI * radio * radio;

        System.out.println("El área de la circunferencia es: " + area + " cm²");
    }
}