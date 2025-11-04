public class Camion extends Vehicule {
    private double capacite;

    public Camion(int id, String marque, String modele, int annee, double capaciteTonnes) {
        super(id, marque, modele, annee);
        this.capacite = capaciteTonnes;
    }

    public double getCapaciteTonnes() { return capacite; }

    @Override
    public String getType() {
        return "Camion";
    }
}