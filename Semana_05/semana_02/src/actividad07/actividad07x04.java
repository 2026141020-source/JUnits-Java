package actividad07;
import java.util.Scanner;

public class actividad07x04 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int n;
        int auto = 1;
        int digito;

        int amarilla = 0;
        int rosa = 0;
        int roja = 0;
        int verde = 0;
        int azul = 0;

        System.out.print("Ingrese cantidad de autos: ");
        n = teclado.nextInt();

        while (auto <= n) {

            System.out.println("\n==============================");
            System.out.println("AUTO " + auto);
            System.out.println("==============================");

            System.out.print("Ingrese el ultimo digito de la placa: ");
            digito = teclado.nextInt();

            if (digito == 1 || digito == 2) {

                amarilla++;

            } else {

                if (digito == 3 || digito == 4) {

                    rosa++;

                } else {

                    if (digito == 5 || digito == 6) {

                        roja++;

                    } else {

                        if (digito == 7 || digito == 8) {

                            verde++;

                        } else {

                            if (digito == 9 || digito == 0) {

                                azul++;
                            }
                        }
                    }
                }
            }

            auto++;
        }

        System.out.println("\n==============================");
        System.out.println("RESULTADO");
        System.out.println("==============================");
        System.out.println("Calcomanias amarillas: " + amarilla);
        System.out.println("Calcomanias rosas: " + rosa);
        System.out.println("Calcomanias rojas: " + roja);
        System.out.println("Calcomanias verdes: " + verde);
        System.out.println("Calcomanias azules: " + azul);

        teclado.close();
    }
}