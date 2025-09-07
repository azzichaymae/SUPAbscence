package Model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ModuleDB {
     private static final String URL = "jdbc:mysql://localhost:3306/gestion-absence";
     private static final String USER = "root";
     private static final String PASSWORD = "";

     public static Connection getConnection() throws SQLException {
          return DriverManager.getConnection(URL, USER, PASSWORD);
     }

     public static List<Modules> getModules(String idClasse) {
          List<Modules> modules = new ArrayList<>();
          String query = "SELECT * FROM Module WHERE ID_Classe = ?";
          try (Connection conn = getConnection();
                    PreparedStatement stmt = conn.prepareStatement(query)) {

               stmt.setString(1, idClasse);
               ResultSet rs = stmt.executeQuery();
               while (rs.next()) {
                    modules.add(
                              new Modules(
                                        rs.getString("Id_Module"),
                                        rs.getString("Titre"),
                                        rs.getString("ID_Classe")));
               }
          } catch (SQLException e) {
               e.printStackTrace();
          }
          return modules;

     }

     

}
