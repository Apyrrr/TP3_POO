package tp3;

public class Libro {
    private String titulo;
    private String autor;
    private int    anioPublicacion;

    public Libro(String titulo, String autor, int anioPublicacion) {
        this.titulo = titulo;
        this.autor = autor;
        setAnioPublicacion(anioPublicacion); // valida al crear
    }

    // Getters
    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public int getAnioPublicacion() { return anioPublicacion; }

    // Setter con validación (año razonable)
    public void setAnioPublicacion(int anio) {
        int anioMin = 1450;   // imprenta moderna aprox.
        int anioMax = 2025;   // año actual
        if (anio >= anioMin && anio <= anioMax) {
            this.anioPublicacion = anio;
        } else {
            System.out.println("⚠ Año inválido (" + anio + "). Se mantiene: " + this.anioPublicacion);
        }
    }

    public void mostrarInfo() {
        System.out.println("[Libro] \"" + titulo + "\" de " + autor +
                " (" + anioPublicacion + ")");
    }
}
