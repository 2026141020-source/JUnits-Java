/*
P4. Ejercicio: ¿Qué mostrará el siguiente código por pantalla?
class ejer4 (
public static void main(String args) (
int uneto-5.
numnum-1*4+1,
System.out.println(num);
Num-4:
num %7 num %3*71,
System.out.println(num);
*/

//RESPUESTA

/*
 LA VERDAD NOSE SI ESTA BIEM PERO TRATE DE ORDENARLO
Posibles errores del programa original:

1. Se utilizaron paréntesis ( ) en lugar de llaves { }.
2. "String args" debe escribirse como "String[] args".
3. "uneto-5" debe corregirse a una declaración válida: "int entero = 5".
4. La asignación de num debe utilizar el signo "=".
5. Las instrucciones deben terminar con punto y coma (;).
6. La operación con "%" debe estar correctamente escrita.
7. System.out.println() debe escribirse correctamente.

Después de corregir estos errores, el programa puede compilar y ejecutarse correctamente.
*/

//CODIGO MODIFICADO

package Actividad_03;

public class P4 {

    public static void main(String[] args) {

        int entero = 5;
        int num = entero - 1 * 4 + 1;

        System.out.println(num);

        num = 4;
        num = num % 7 + num % 3 * 71;

        System.out.println(num);
    }
}

