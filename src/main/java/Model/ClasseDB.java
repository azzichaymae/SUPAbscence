package Model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ClasseDB {
      private static final String URL = "jdbc:mysql://localhost:3306/gestion-absence";
     private static final String USER = "root";
     private static final String PASSWORD = "";

     public static Connection getConnection() throws SQLException {
          return DriverManager.getConnection(URL, USER, PASSWORD);
     }

     public static List<Classe> getClasses(String idFormation) {
          List<Classe> classes = new ArrayList<>();
          String query = "SELECT * FROM Classe WHERE ID_Formation = ?";
          try (Connection conn = getConnection();
                    PreparedStatement stmt = conn.prepareStatement(query)) {
               
               stmt.setString(1, idFormation);
               ResultSet rs = stmt.executeQuery();
               while (rs.next()) {
                    classes.add(
                         new Classe(
                              rs.getString("Id_Classe"),
                               rs.getString("ID_Formation")
                              ));
               }
          } catch (SQLException e) {
               e.printStackTrace();
          }
          return classes;

     }

}
