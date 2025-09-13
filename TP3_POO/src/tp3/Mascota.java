package tp3;

public class Mascota {
    String nombre;
    String especie; // perro, gato, etc.
    int    edad;

    public void mostrarInfo() {
        System.out.println("[Mascota] " + nombre + " (" + especie + "), edad: " + edad);
    }

    public void cumplirAnios() {
        edad++;
        System.out.println("¡Cumplió años! Nueva edad: " + edad);
    }
}
