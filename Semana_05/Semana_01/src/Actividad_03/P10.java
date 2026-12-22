/*
P10. Ejercicio: realiza un programa con una variable entera t que contiene un tiempo en segundos y queremos conocer este tiempo pero expresado en horas, minutos y segundos.

*/

//CODIGO FUNCIONANDO

package Actividad_03;

public class P10 {

    public static void main(String[] args) {

        int t = 7380;

        int horas = t / 3600;
        int minutos = (t % 3600) / 60;
        int segundos = t % 60;

        System.out.println("Horas: " + horas);
        System.out.println("Minutos: " + minutos);
        System.out.println("Segundos: " + segundos);
    }
}