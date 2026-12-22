
package semana07;

public class Libro {

    private String ISBN;
    private String titulo;
    private String escritor;
    private int anioPublicacion;
    private int unidades;
    private double precio;

    public Libro(String ISBN, String titulo, String escritor,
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

    public String getTitulo() {
        return titulo;
    }

    public String getEscritor() {
        return escritor;
    }

    public int getAnioPublicacion() {
        return anioPublicacion;
    }

    public int getUnidades() {
        return unidades;
    }

    public double getPrecio() {
        return precio;
    }

    @Override
    public String toString() {
        return "ISBN: " + ISBN
                + " | Titulo: " + titulo
                + " | Escritor: " + escritor
                + " | Año: " + anioPublicacion
                + " | Unidades: " + unidades
                + " | Precio: " + String.format("%.2f", precio);
    }
}

