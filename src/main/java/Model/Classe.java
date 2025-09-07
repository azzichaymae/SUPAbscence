package Model;


public class Classe {
    private String idClasse;
    private String formation; // Reference to another class (e.g., Formation)

    // --- Constructors ---
    public Classe() {
        // No-arg constructor
    }

    public Classe(String idClasse, String formation) {
        this.idClasse = idClasse;
        this.formation = formation;
    }

    // --- Getters & Setters ---
    public String getIdClasse() {
        return idClasse;
    }

   

   

    public String getFormation() {
        return formation;
    }

    

    // --- Optional toString() for debugging ---
    @Override
    public String toString() {
        return idClasse
               
                ;
    }
}

