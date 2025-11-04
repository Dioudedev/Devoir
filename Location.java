public class Location {
    private int id;
    private Client client;
    private Vehicule vehicule;
    private Date dateDebut;
    private int duree;

    public Location(int id, Client client, Vehicule vehicule, Date dateDebut, int duree) {
        this.id = id;
        this.client = client;
        this.vehicule = vehicule;
        this.dateDebut = dateDebut;
        this.duree = duree;
        vehicule.setDisponible(false); 
    }

    public double calculerMontant() {
        return duree * vehicule.getPrixLocationParJour();
    }

    public void terminer() {
        vehicule.setDisponible(true);
    }

    @Override
    public String toString() {
        return String.format("Location{id=%d, client=%s, vehicule=%s, date=%s, durée=%dj, total=%.2f€}",
                id, client.getNomComplet(), vehicule.getType() + " " + vehicule.getMarque(),
                dateDebut, duree, calculerMontant());
    }
}