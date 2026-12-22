package semana05;

public class actividad04 {
	
	public static int vocales(String cd) {

        // Caso base
        if (cd == null || cd.isEmpty()) {
            return 0;
        }

        // Obtener la primera letra
        char letra = Character.toLowerCase(cd.charAt(0));

        // Comprobar si la letra es una vocal
        if (letra == 'a' || letra == 'á' ||
            letra == 'e' || letra == 'é' ||
            letra == 'i' || letra == 'í' ||
            letra == 'o' || letra == 'ó' ||
            letra == 'u' || letra == 'ú' ||
            letra == 'ü') {

            return 1 + vocales(cd.substring(1));

        } else {
            return vocales(cd.substring(1));
        }
    }

    public static void main(String[] args) {

        String texto = "Hola mundo";

        int resultado = vocales(texto);

        System.out.println("Texto: " + texto);
        System.out.println("Cantidad de vocales: " + resultado);
    }
}
