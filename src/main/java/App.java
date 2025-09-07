import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {
    
    public static void main(String[] args) throws Exception {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) throws Exception {
    Stage main = new Stage();
    Parent root =FXMLLoader.load(getClass().getResource("./fxmlDocs/LogoPage.fxml"));
    Scene interfScene = new Scene(root);
    interfScene.getStylesheets().add(getClass().getResource("style.css").toExternalForm());
    main.setScene(interfScene);
    main.show();
    }
}
