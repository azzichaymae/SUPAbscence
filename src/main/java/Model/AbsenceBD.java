package Model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class AbsenceBD {
     private static final String URL = "jdbc:mysql://localhost:3306/gestion-absence";
     private static final String USER = "root";
     private static final String PASSWORD = "";

     public static Connection getConnection() throws SQLException {
          return DriverManager.getConnection(URL, USER, PASSWORD);
     }

     public static List<Absence> getAbsenceList(int idProf) {
          List<Absence> absences = new ArrayList<>();
          String query = "SELECT * FROM Absence WHERE ID_Professeur= ? AND Date=? ";
          try (Connection conn = getConnection();
                    PreparedStatement stmt = conn.prepareStatement(query)) {
               stmt.setInt(1, idProf);
               stmt.setDate(2, java.sql.Date.valueOf(LocalDate.now()));
               ResultSet rs = stmt.executeQuery();
               while (rs.next()) {
                    absences.add(
                              new Absence(
                                        rs.getInt("Id_Absence"),
                                        rs.getDate("Date"),
                                        rs.getString("Seance"),
                                        rs.getInt("ID_Etudiant"),

                                        rs.getString("ID_Module"),
                                        rs.getInt("ID_Professeur")));
               }
          } catch (SQLException e) {
               e.printStackTrace();
          }
          return absences;

     }

     public static boolean addAbsence(LocalDate date, int idEtud, String module, String heure, int idProf)
               throws SQLException {
          String sql = "INSERT INTO `Absence` (`Id_Absence`, `Date`, `ID_Etudiant`, `ID_Module`, `Seance`, `ID_Professeur`) VALUES (NULL, ?, ?, ?, ?, ?);";
          try (Connection conn = getConnection();
                    PreparedStatement pstmt = conn.prepareStatement(sql)) {
               pstmt.setDate(1, java.sql.Date.valueOf(date));
               pstmt.setInt(2, idEtud);
               pstmt.setString(3, module);
               pstmt.setString(4, heure);
               pstmt.setInt(5, idProf);
               return pstmt.executeUpdate() > 0;
          }

     }

}
