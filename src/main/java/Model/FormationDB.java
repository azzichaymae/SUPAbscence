package Model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class FormationDB {
      private static final String URL = "jdbc:mysql://localhost:3306/gestion-absence";
     private static final String USER = "root";
     private static final String PASSWORD = "";

     public static Connection getConnection() throws SQLException {
          return DriverManager.getConnection(URL, USER, PASSWORD);
     }
      public static List<Formation> getFormations() {
          List<Formation> formations = new ArrayList<>();
          String query = "SELECT * FROM Formation";
          try (Connection conn = getConnection();
                    PreparedStatement stmt = conn.prepareStatement(query)) {
               ResultSet rs = stmt.executeQuery();
               while (rs.next()) {
                    formations.add(
                         new Formation(
                              rs.getString("Id_Formation"),
                               rs.getString("Titre")
                              ));
               }
          } catch (SQLException e) {
               e.printStackTrace();
          }
          return formations;

     }

}
