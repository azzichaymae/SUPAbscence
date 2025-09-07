package Controllers;

import java.io.IOException;
import java.sql.SQLException;

import Model.LoginDB;
import Model.Professeur;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class LoginController {

    @FXML
    private TextField ID;

    @FXML
    private Button connectBtn;

    @FXML
    private TextField mdp;

    @FXML
    private Label errorLabel;

    @FXML
    void connectUser(ActionEvent event) throws IOException, SQLException {
        String loginProf = ID.getText();
        String password = mdp.getText();
        if (loginProf.isEmpty() || password.isEmpty()) {
            errorLabel.setText("Veuillez remplire les champs !");
            return;
        } else {
            int id = LoginDB.getIdProfesseur(ID.getText());

            boolean checkLogin = LoginDB.checkLogin(loginProf, password);
            if (checkLogin) {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("../fxmlDocs/form.fxml"));
                Parent root = loader.load();
                FormController formController = loader.getController();
                formController.setUserId(id);
                Scene login = new Scene(root);
                login.getStylesheets().add(getClass().getResource("../style.css").toExternalForm());
                Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                stage.setScene(login);
                stage.show();
            } else {
                errorLabel.setText("Identifiant/Mot de passe incorrect");

            }

        }

    }

}
