package actividad02;

import java.util.Scanner;

public class P7 {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        double catetoA, catetoB;
        double hipotenusa;
        double anguloA, anguloB;

        System.out.print("Ingrese el primer cateto: ");
        catetoA = entrada.nextDouble();

        System.out.print("Ingrese el segundo cateto: ");
        catetoB = entrada.nextDouble();

        hipotenusa = Math.sqrt((catetoA * catetoA) + (catetoB * catetoB));

        anguloA = Math.toDegrees(Math.atan2(catetoA, catetoB));
        anguloB = Math.toDegrees(Math.atan2(catetoB, catetoA));

        System.out.println("Hipotenusa: " + hipotenusa);
        System.out.println("Angulo A: " + anguloA + " grados");
        System.out.println("Angulo B: " + anguloB + " grados");

        entrada.close();
    }
}