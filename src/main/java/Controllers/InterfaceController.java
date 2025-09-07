package Controllers;
import java.io.IOException;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class InterfaceController {

    @FXML
    private Button btnConnexion;

     @FXML
     void connexion(ActionEvent event) throws IOException {
          Parent root = FXMLLoader.load(getClass().getResource("../fxmlDocs/Login.fxml"));
          Scene login = new Scene(root);
          login.getStylesheets().add(getClass().getResource("../style.css").toExternalForm());
          Stage stage = (Stage) ((Node)event.getSource()).getScene().getWindow();
          stage.setScene(login);
          stage.show();

    }

}
