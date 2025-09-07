package Model;

public class Modules {
     private String ID_Module;
     private String Titre;
     private String ID_Classe; 

     public Modules(String idModule, String titre, String ID_Classe){
          this.ID_Module = idModule;
          this.Titre = titre;
          this.ID_Classe = ID_Classe;
     }
     public String getID_Module(){
          return ID_Module;
     }
     public String getTitre(){
          return Titre;
     }
     public String getID_Classe(){
          return ID_Classe;
     }
     @Override
     public String toString() {
         return ID_Module; // Display the module name in the ComboBox
     }
     
   
}
