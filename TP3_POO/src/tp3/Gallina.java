package tp3;

public class Gallina {
    int idGallina;
    int edad;           // en años
    int huevosPuestos;  // contador acumulado

    public void ponerHuevo() {
        huevosPuestos++;
        System.out.println("Gallina " + idGallina + " puso un huevo. Total: " + huevosPuestos);
    }

    public void envejecer() {
        edad++;
        System.out.println("Gallina " + idGallina + " envejeció. Nueva edad: " + edad);
    }

    public void mostrarEstado() {
        System.out.println("[Gallina] id=" + idGallina + ", edad=" + edad +
                ", huevosPuestos=" + huevosPuestos);
    }
}
