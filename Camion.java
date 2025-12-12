public class Camion extends Vehiculo {

    private double alturaMetros;

    public Camion(int numeroPasajeros, boolean tieneTripulacion, int numeroRuedas,
                  String fechaMatriculacion, double alturaMetros) {

        super(numeroPasajeros, tieneTripulacion, numeroRuedas, fechaMatriculacion, "Tierra");
        this.tipoVehiculo = "Camión";
        this.alturaMetros = alturaMetros;
    }

    @Override
    public void mostrarDatos() {
        super.mostrarDatos();
        System.out.println("Altura: " + alturaMetros + " metros");
    }
}
