package Model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LoginDB {
     private static final String URL = "jdbc:mysql://localhost:3306/gestion-absence";
     private static final String USER = "root";
     private static final String PASSWORD = "";

     public static Connection getConnection() throws SQLException {
          return DriverManager.getConnection(URL, USER, PASSWORD);
     }

     public static boolean checkLogin(String id, String password) {
          try (Connection connection = getConnection()) {
               String query = "SELECT * FROM Professeur WHERE Login = ? AND Password = ?";
               try (PreparedStatement statement = connection.prepareStatement(query)) {
                    statement.setString(1, id);
                    statement.setString(2, password);
                    try (ResultSet resultSet = statement.executeQuery()) {
                         return resultSet.next();
                    }
               }
          } catch (SQLException e) {
               e.printStackTrace();
          }
          return false;
     }

     public static int getIdProfesseur(String login) throws SQLException {
          try (Connection connection = getConnection()) {
               String query = "SELECT ID_Professeur FROM Professeur WHERE Login = ?";
               try (PreparedStatement statement = connection.prepareStatement(query)) {
                    statement.setString(1, login);
                    try (ResultSet resultSet = statement.executeQuery()) {
                         if (resultSet.next()) {
                              return resultSet.getInt("ID_Professeur");
                         }

                    }
               } catch (SQLException e) {
                    e.printStackTrace();
               }
               return -1;
          }

     }

}
