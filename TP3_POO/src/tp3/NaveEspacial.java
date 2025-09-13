package tp3;

public class NaveEspacial {
    String nombre;
    int combustible;         // unidades actuales
    int capacidadMax = 100;  // tope de tanque (puede ajustarse)

    public void despegar() {
        if (combustible > 0) {
            System.out.println("La nave " + nombre + " despegó.");
        } else {
            System.out.println("No hay combustible para despegar.");
        }
    }

    // Avanza 'distancia' unidades, consumiendo 1 de combustible por unidad
    public void avanzar(int distancia) {
        if (distancia <= 0) {
            System.out.println("Distancia inválida.");
            return;
        }
        if (combustible >= distancia) {
            combustible -= distancia;
            System.out.println("Avanzó " + distancia + " u. Combustible restante: " + combustible);
        } else {
            System.out.println("Combustible insuficiente. Necesita " + distancia +
                    " y tiene " + combustible);
        }
    }

    // Recarga sin superar el tope
    public void recargarCombustible(int cantidad) {
        if (cantidad <= 0) {
            System.out.println("Cantidad inválida de recarga.");
            return;
        }
        int antes = combustible;
        combustible = Math.min(capacidadMax, combustible + cantidad);
        System.out.println("Recarga: +" + cantidad + " (de " + antes + " → " + combustible + ")");
        if (combustible == capacidadMax) {
            System.out.println("Tanque al máximo (" + capacidadMax + ").");
        }
    }

    public void mostrarEstado() {
        System.out.println("[Nave] " + nombre + " - Combustible: " + combustible +
                "/" + capacidadMax);
    }
}
