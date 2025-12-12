import java.util.ArrayList;
import java.util.List;

public class FerryControlPolimorfico {

    public static void main(String[] args) {

        List<Vehiculo> listaVehiculos = new ArrayList<>();

        listaVehiculos.add(new Coche(5, false, "15/03/2022", true));
        listaVehiculos.add(new Camion(2, true, 18, "01/01/2018", 4.10));
        listaVehiculos.add(new Lancha(8, true, "20/07/2023", true));
        listaVehiculos.add(new Vehiculo(1, false, 2, "10/06/2024", "Tierra"));

        System.out.println("--- Vehículos polimórficos ---");
        for (Vehiculo v : listaVehiculos) {
            v.mostrarDatos();
            System.out.println();
        }
    }
}
