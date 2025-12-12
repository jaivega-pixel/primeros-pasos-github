import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FerryControl {

    public static void main(String[] args) {

        List<Vehiculo> listaVehiculos = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        for (int i = 0; i < 2; i++) {
            System.out.println("\nVehículo " + (i + 1));
            Vehiculo v = Vehiculo.leerDatos(scanner);
            listaVehiculos.add(v);
        }

        System.out.println("\n--- Vehículos embarcados ---");
        for (Vehiculo v : listaVehiculos) {
            v.mostrarDatos();
            System.out.println();
        }

        scanner.close();
    }
}
