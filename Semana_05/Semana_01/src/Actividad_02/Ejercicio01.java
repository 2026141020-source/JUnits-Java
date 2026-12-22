package Actividad_02;

public class Ejercicio01 {

    public static void main(String[] args) {

        // PREGUNTA 1 
        System.out.println("1. ¿En Java generalmente un programa consta de varias clases");
        System.out.println("   las cuales se compilan en un único fichero.?");
        System.out.println("   RESPUESTA: FALSA");
        System.out.println("   Porque un programa en Java puede tener varias clases, pero");
        System.out.println("   cada clase se compila normalmente en su propio archivo .class,");
        System.out.println("   no todas en un único fichero.");
        System.out.println();

 
        
        // PREGUNTA 2
        System.out.println("2. El método main puede ser static o no. En caso de no ser static");
        System.out.println("   puede haber varios en un mismo programa.");
        System.out.println("   RESPUESTA: FALSA");
        System.out.println("   Porque el método main tradicional debe ser static para que Java");
        System.out.println("   pueda inic  iar la ejecución del programa sin crear un objeto.");
        System.out.println("   Un programa puede tener diferentes métodos, pero el main es");
        System.out.println("   el método que se utiliza como punto de entrada del programa.");
        System.out.println();


        // PREGUNTA 3
        System.out.println("3. Los métodos y funciones difieren en Java en que los primeros");
        System.out.println("   no devuelven ningún valor.");
        System.out.println("   RESPUESTA: FALSA");
        System.out.println("   Porque en Java se utilizan métodos, y un método puede devolver");
        System.out.println("   un valor como int, double o char, o también puede no devolver");
        System.out.println("   ningún valor cuando se utiliza void.");
        System.out.println();


        // PREGUNTA 4
        System.out.println("4. Es posible hacer byte a = 200. El único problema es que como");
        System.out.println("   una variable byte solamente almacena hasta el valor 127 la variable");
        System.out.println("   a valdrá solo 127.");
        System.out.println("   RESPUESTA: FALSA");
        System.out.println("   Porque una variable de tipo byte solamente puede almacenar");
        System.out.println("   valores desde -128 hasta 127. Por lo tanto, byte a = 200;");
        System.out.println("   no es válido en Java y produce un error de compilación.");
        System.out.println("   La variable a no toma automáticamente el valor 127.");
    }

}