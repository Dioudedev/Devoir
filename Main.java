public class Main {
    public static void main(String[] args) {
        ParcAuto parc = new ParcAuto();


        Voiture v1 = new Voiture(1, "Toyota", "Yaris", 50, 5);
        Camion c1 = new Camion(2, "Mercedes", "Actros", 120, 10);

        parc.ajouterVehicule(v1);
        parc.ajouterVehicule(c1);
        Client cl1 = new Client(1, "Dioulde-Diallo");
        parc.afficherVehiculesDisponibles();
        parc.louerVehicule(cl1, v1, new Date(6, 12, 2025), 4);
        parc.afficherVehiculesDisponibles();
        parc.afficherLocations();
    }
}