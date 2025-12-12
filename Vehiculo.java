import java.util.Scanner;

public class Vehiculo {

    private int numeroPasajeros;
    private boolean tieneTripulacion;
    private int numeroRuedas;
    private String fechaMatriculacion;
    private String medioDesplazamiento;

    protected String tipoVehiculo = "Genérico";

    public Vehiculo(int numeroPasajeros, boolean tieneTripulacion, int numeroRuedas,
                    String fechaMatriculacion, String medioDesplazamiento) {
        this.numeroPasajeros = numeroPasajeros;
        this.tieneTripulacion = tieneTripulacion;
        this.numeroRuedas = numeroRuedas;
        this.fechaMatriculacion = fechaMatriculacion;
        this.medioDesplazamiento = medioDesplazamiento;
    }

    public void mostrarDatos() {
        System.out.println("Tipo: " + tipoVehiculo);
        System.out.println("Pasajeros: " + numeroPasajeros);
        System.out.println("Tripulación: " + (tieneTripulacion ? "Sí" : "No"));
        System.out.println("Ruedas: " + numeroRuedas);
        System.out.println("Fecha matriculación: " + fechaMatriculacion);
        System.out.println("Medio: " + medioDesplazamiento);
    }

    public static Vehiculo leerDatos(Scanner scanner) {

        System.out.print("Número de pasajeros: ");
        int pasajeros = scanner.nextInt();

        System.out.print("¿Tiene tripulación? (true/false): ");
        boolean trip = scanner.nextBoolean();

        System.out.print("Número de ruedas: ");
        int ruedas = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Fecha de matriculación: ");
        String fecha = scanner.nextLine();

        System.out.print("Medio de desplazamiento: ");
        String medio = scanner.nextLine();

        return new Vehiculo(pasajeros, trip, ruedas, fecha, medio);
    }
}
