package actividad06;

import java.util.Scanner;

public class actividad06x08 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int voto = 1;
        int candidato;

        int candidato1 = 0;
        int candidato2 = 0;
        int candidato3 = 0;

        int ganador;
        int votosGanador;

        while (voto <= 2500000) {

            System.out.print("Ingrese candidato votado (1, 2 o 3): ");
            candidato = teclado.nextInt();

            if (candidato == 1) {

                candidato1++;

            } else {

                if (candidato == 2) {

                    candidato2++;

                } else {

                    if (candidato == 3) {

                        candidato3++;

                    }
                }
            }

            voto++;
        }

        if (candidato1 > candidato2 && candidato1 > candidato3) {

            ganador = 1;
            votosGanador = candidato1;

        } else {

            if (candidato2 > candidato1 && candidato2 > candidato3) {

                ganador = 2;
                votosGanador = candidato2;

            } else {

                ganador = 3;
                votosGanador = candidato3;
            }
        }

        System.out.println("\n==============================");
        System.out.println("RESULTADO DE LA VOTACION");
        System.out.println("==============================");
        System.out.println("Candidato ganador: " + ganador);
        System.out.println("Cantidad de votos: " + votosGanador);

        teclado.close();
    }
}