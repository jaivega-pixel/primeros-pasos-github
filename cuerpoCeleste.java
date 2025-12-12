public class CuerpoCeleste {

    private static final double G = 6.674E-11;

    private final int id;
    private final String nombre;
    private final double masa;
    private final double densidad;
    private final double diametro;
    private final double distanciaAlSol;

    public CuerpoCeleste(int id, String nombre, double masa, double densidad,
                         double diametro, double distanciaAlSol) {
        this.id = id;
        this.nombre = nombre;
        this.masa = masa;
        this.densidad = densidad;
        this.diametro = diametro;
        this.distanciaAlSol = distanciaAlSol;
    }

    public double getMasa() {
        return masa;
    }

    public String getNombre() {
        return nombre;
    }

    public double calcularAtraccionGravitatoria(CuerpoCeleste otroCuerpo,
                                                 double distanciaEntreCuerpos) {

        if (distanciaEntreCuerpos <= 0) {
            throw new IllegalArgumentException("La distancia debe ser positiva.");
        }

        return G * (this.masa * otroCuerpo.getMasa()) /
               (distanciaEntreCuerpos * distanciaEntreCuerpos);
    }
}
