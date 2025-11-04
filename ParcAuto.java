import java.util.ArrayList;
import java.util.List;

public class ParcAuto {
    private List<Vehicule> vehicules = new ArrayList<>();
    private List<Location> locations = new ArrayList<>();

    public void ajouterVehicule(Vehicule v) {
        vehicules.add(v);
    }

    public void afficherVehiculesDisponibles() {
        System.out.println("=== Véhicules disponibles ===");
        for (Vehicule v : vehicules) {
            if (v.isDisponible()) {
                System.out.println(v);
            }
        }
    }

    public void louerVehicule(Client client, Vehicule vehicule, Date date, int duree) {
        if (vehicule.isDisponible()) {
            Location l = new Location(locations.size() + 1, client, vehicule, date, duree);
            locations.add(l);
            System.out.println(" Location effectuée : " + l);
        } else {
            System.out.println("Véhicule non disponible : " + vehicule);
        }
    }

    public void afficherLocations() {
        System.out.println("=== Liste des locations ===");
        for (Location l : locations) {
            System.out.println(l);
        }
    }
}
