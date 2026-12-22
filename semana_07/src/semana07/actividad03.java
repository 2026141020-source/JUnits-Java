
package semana07;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

public class actividad03 {

    private String ISBN;
    private String titulo;
    private String escritor;
    private int anioPublicacion;
    private int unidades;
    private double precio;

    public actividad03(String ISBN, String titulo, String escritor,
                 int anioPublicacion, int unidades, double precio) {
        this.ISBN = ISBN;
        this.titulo = titulo;
        this.escritor = escritor;
        this.anioPublicacion = anioPublicacion;
        this.unidades = unidades;
        this.precio = precio;
    }

    public String getISBN() {
        return ISBN;
    }

    public String getEscritor() {
        return escritor;
    }

    public double getPrecio() {
        return precio;
    }

    @Override
    public String toString() {
        DecimalFormat formato = new DecimalFormat(
            "0.00",
            DecimalFormatSymbols.getInstance(Locale.forLanguageTag("es-PE"))
        );

        return "Libro [ISBN = " + ISBN
            + ", Titulo = " + titulo
            + ", Escritor = " + escritor
            + ", AnioPublicacion = " + anioPublicacion
            + ", NumeroUnidades = " + unidades
            + ", Precio = " + formato.format(precio) + "]";
    }
}
