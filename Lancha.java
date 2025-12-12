public class Lancha extends Vehiculo {

    private boolean tieneCabina;

    public Lancha(int numeroPasajeros, boolean tieneTripulacion,
                  String fechaMatriculacion, boolean tieneCabina) {

        super(numeroPasajeros, tieneTripulacion, 0, fechaMatriculacion, "Agua");
        this.tipoVehiculo = "Lancha";
        this.tieneCabina = tieneCabina;
    }

    @Override
    public void mostrarDatos() {
        super.mostrarDatos();
        System.out.println("Cabina: " + (tieneCabina ? "Sí" : "No"));
    }
}
