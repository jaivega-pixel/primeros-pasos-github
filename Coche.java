public class Coche extends Vehiculo {

    private boolean esDeCincoPuertas;

    public Coche(int numeroPasajeros, boolean tieneTripulacion,
                 String fechaMatriculacion, boolean esDeCincoPuertas) {

        super(numeroPasajeros, tieneTripulacion, 4, fechaMatriculacion, "Tierra");
        this.tipoVehiculo = "Coche";
        this.esDeCincoPuertas = esDeCincoPuertas;
    }

    @Override
    public void mostrarDatos() {
        super.mostrarDatos();
        System.out.println("Puertas: " + (esDeCincoPuertas ? "Cinco" : "Tres"));
    }
}
