package tp3;

public class Main {
    public static void main(String[] args) {

        System.out.println("=== 1) Registro de Estudiantes ===");
        Estudiante e1 = new Estudiante();
        e1.nombre = "Akier";
        e1.apellido = "Aguirrezabala";
        e1.curso = "POO";
        e1.calificacion = 7.5;
        e1.mostrarInfo();
        e1.subirCalificacion(1.0);
        e1.bajarCalificacion(0.5);
        e1.mostrarInfo();

        System.out.println("\n=== 2) Registro de Mascotas ===");
        Mascota m1 = new Mascota();
        m1.nombre = "Luna";
        m1.especie = "Gato";
        m1.edad = 2;
        m1.mostrarInfo();
        m1.cumplirAnios();
        m1.mostrarInfo();

        System.out.println("\n=== 3) Encapsulamiento con Libro ===");
        Libro lib = new Libro("El Hobbit", "J.R.R. Tolkien", 1937);
        lib.mostrarInfo();
        // intento inválido
        lib.setAnioPublicacion(1200);
        // intento válido
        lib.setAnioPublicacion(1950);
        lib.mostrarInfo();

        System.out.println("\n=== 4) Gestión de Gallinas ===");
        Gallina g1 = new Gallina();
        g1.idGallina = 101;
        g1.edad = 1;
        Gallina g2 = new Gallina();
        g2.idGallina = 102;
        g2.edad = 2;

        g1.ponerHuevo(); g1.ponerHuevo(); g1.envejecer();
        g2.envejecer();  g2.ponerHuevo();

        g1.mostrarEstado();
        g2.mostrarEstado();

        System.out.println("\n=== 5) Simulación de Nave Espacial ===");
        NaveEspacial n1 = new NaveEspacial();
        n1.nombre = "Andrómeda";
        n1.combustible = 50;  // como pide el enunciado
        n1.mostrarEstado();
        n1.despegar();
        // intentar avanzar sin recargar (si querés forzar insuficiencia, probá distancia > 50)
        n1.avanzar(60);       // debería avisar que no alcanza
        n1.recargarCombustible(40); // recarga sin superar tope
        n1.avanzar(60);       // ahora sí alcanza
        n1.mostrarEstado();
    }
}
