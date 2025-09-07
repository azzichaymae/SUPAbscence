package Model;

import java.sql.Date;
import java.time.LocalDate;

public class Absence {
    private int idAbsence;
    private Date date;      
    private String duree;       

    private int etudiant;
    private String module;
    private int professeur;
    
  
    public Absence() {
        // No-arg constructor
    }

    public Absence(int idAbsence, Date date, String duree,
                   int etudiant, String module, int professeur) {
        this.idAbsence = idAbsence;
        this.date = date;
        this.duree = duree;
        this.etudiant = etudiant;
        this.module = module;
        this.professeur = professeur;
    }

    public int getIdAbsence() {
        return idAbsence;
    }

    

    public Date getDate() {
        return date;
    }

    

    public String getDuree() {
        return duree;
    }

    

    public int getEtudiant() {
        return etudiant;
    }

    

    public String getModule() {
        return module;
    }

    

    public int getProfesseur() {
        return professeur;
    }
    public String toString() {
        return "Absence [idAbsence=" + idAbsence + ", date=" + date 
        + ", duree=" + duree + ", etudiant=" + etudiant
        + ", module=" + module + ", professeur=" + professeur + "]";
    }
}
