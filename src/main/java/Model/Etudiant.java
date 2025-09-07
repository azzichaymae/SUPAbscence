package Model;

public class Etudiant {
    private int id;
    private String nom;
    private String prenom;
    private String email;
    private String classe; // Reference to another class (e.g., Classe)

    // --- Constructors ---
    public Etudiant() {
        // No-arg constructor
    }

    public Etudiant(int id, String nom, String prenom, String email, String classe) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.classe = classe;
    }

    // --- Getters & Setters ---
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getClasse() {
        return classe;
    }

    public void setClasse(String classe) {
        this.classe = classe;
    }

    // --- Optional toString() for debugging ---
    @Override
    public String toString() {
        return nom +" "+ prenom ;
    }
}
