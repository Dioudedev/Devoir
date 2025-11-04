public class Client {
    private int id;
    private String nom;

    public Client(int id, String nom) {
        this.id = id;
        this.nom = nom;
    }

    public int getId() { return id; }
    public String getNomComplet() {
         return nom ; 
    }

    @Override
    public String toString() {
        return String.format("Client{id=%d, nom='%s %s'}", id, nom);
    }
}