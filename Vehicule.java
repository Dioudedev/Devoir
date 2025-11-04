public abstract class Vehicule {
    private int id;
    private String marque;
    private String modele;
    private int annee;
    private boolean disponible = true;

    public Vehicule(int id, String marque, String modele, int annee) {
        this.id = id;
        this.marque = marque;
        this.modele = modele;
        this.annee = annee;
    }

    public int getId() { return id; }
    public String getMarque() { return marque; }
    public String getModele() { return modele; }
    public double getPrixLocationParJour() { 
        return annee; 
    }
    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }

    // Méthode abstraite (à redéfinir selon le type de véhicule)
    public abstract String getType();

    @Override
    public String toString() {
        return String.format("[%s] %s %s (%.2f€/jour) - dispo: %b",
                getType(), marque, modele, annee, disponible);
    }
}