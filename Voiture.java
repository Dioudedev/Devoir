public class Voiture extends Vehicule {
    private int nombre_Portes;

    public Voiture(int id, String marque, String modele, int annee, int nombreDePortes) {
        super(id, marque, modele, annee);
        this.nombre_Portes = nombreDePortes;
    }

    public int getNombreDePortes() { return nombre_Portes; }

    @Override
    public String getType() {
        return "Voiture";
    }
}