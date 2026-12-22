
/*P9. Ejercicio: dentro de una clase joven tenemos las variables edad, nivel de estudios e ingresos. Necesitamos almacenar en la variable booleana Jasp el valor:
Verdadero: si la edad es menor o igual a 28 y el nivel de estudios es mayor de tres, o bien, la edad es menor de 30 y los ingresos superan los 28.000 euros. Falso: en caso contrario.
Escribe el código necesario (2 lineas).*/


 //CODIGO FUNCIONANDO
package Actividad_03;

public class P9 {

    public static void main(String[] args) {

        int edad = 25, nivelEstudios = 4, ingresos = 20000;
        boolean Jasp = (edad <= 28 && nivelEstudios > 3) || (edad < 30 && ingresos > 28000);

        System.out.println(Jasp);
    }
}
