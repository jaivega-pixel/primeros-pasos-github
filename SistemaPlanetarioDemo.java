public class SistemaPlanetarioDemo {

    public static void main(String[] args) {

        CuerpoCeleste tierra = new CuerpoCeleste(
            3, "Tierra",
            5.972E24,
            5510.0,
            12742000.0,
            1.496E11
        );

        CuerpoCeleste marte = new CuerpoCeleste(
            4, "Marte",
            6.417E23,
            3933.0,
            6779000.0,
            2.279E11
        );

        double distanciaMinima = 55.0E9;

        double fuerza = tierra.calcularAtraccionGravitatoria(marte, distanciaMinima);

        System.out.println("--- Sistema Planetario ---");
        System.out.println("Cuerpo 1: " + tierra.getNombre());
        System.out.println("Cuerpo 2: " + marte.getNombre());
        System.out.printf("Fuerza gravitatoria: %.4e Newtons\n", fuerza);
    }
}
