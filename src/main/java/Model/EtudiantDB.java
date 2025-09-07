
package Model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import com.mysql.cj.log.Log;

import javafx.concurrent.Task;

public class EtudiantDB {

     private static final String URL = "jdbc:mysql://localhost:3306/gestion-absence";
     private static final String USER = "root";
     private static final String PASSWORD = "";

     public static Connection getConnection() throws SQLException {
          return DriverManager.getConnection(URL, USER, PASSWORD);
     }

     public static int getEtudiantID(String nom, String prenom) {
          String query = "SELECT IdEtudiant FROM Etudiant where Nom= ? and Prenom=?;";
          try (Connection conn = getConnection();
                    PreparedStatement pstmt = conn.prepareStatement(query)) {
               pstmt.setString(1, nom);
               pstmt.setString(2, prenom);
               ResultSet rs = pstmt.executeQuery();
               if (rs.next()) {
                    return rs.getInt("IdEtudiant");
               }
          } catch (SQLException e) {
               System.out.println(e.getMessage());
          }
          return 0;
     }

     public static List<Etudiant> getEtudiant2(String classe) {
          List<Etudiant> etudiants = new ArrayList<>();
          String query = "SELECT * FROM Etudiant WHERE ID_Classe= ?";
          try (Connection conn = getConnection();
                    PreparedStatement stmt = conn.prepareStatement(query)) {
               stmt.setString(1, classe);
               ResultSet rs = stmt.executeQuery();
               while (rs.next()) {
                    etudiants.add(
                              new Etudiant(
                                        rs.getInt("IdEtudiant"),
                                        rs.getString("Nom"),
                                        rs.getString("Prenom"),
                                        rs.getString("Email"),
                                        rs.getString("ID_Classe")));
               }
          } catch (SQLException e) {
               e.printStackTrace();
          }
          return etudiants;

     }

     public static String getFullName(int id) {
          String query = "SELECT Nom, Prenom FROM Etudiant WHERE IdEtudiant = ?";
          try (Connection conn = getConnection();
                    PreparedStatement pstmt = conn.prepareStatement(query)) {
               pstmt.setInt(1, id);
               ResultSet rs = pstmt.executeQuery();
               if (rs.next()) {
                    return rs.getString("Nom") + " " + rs.getString("Prenom");
               }
          } catch (SQLException e) {
               System.out.println(e.getMessage());
          }
          return "";
     }

}
