package Model;


public class Formation {
    private String idFormation;
    private String titre;
    

    // --- Constructors ---
    public Formation() {
        // No-arg constructor
    }

    public Formation(String idFormation, String titre) {
        this.idFormation = idFormation;
        this.titre = titre;
    }

    // --- Getters & Setters ---
    public String getIdFormation() {
        return idFormation;
    }

    

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

   

    // --- Optional toString() for debugging ---
    @Override
    public String toString() {
        return  titre ;
    }
}

