package Controllers;

import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import Model.Absence;
import Model.AbsenceBD;
import Model.Classe;
import Model.ClasseDB;
import Model.Etudiant;
import Model.EtudiantDB;
import Model.Formation;
import Model.FormationDB;
import Model.ModuleDB;
import Model.Modules;
import Utils.ExcelExporter;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.TreeItem;
import javafx.scene.control.TreeView;
import javafx.scene.control.cell.CheckBoxTableCell;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;


public class FormController {

    @FXML
    private TreeView<String> sidebarTreeView;

    @FXML
    private ComboBox<String> timeDropdown;

    @FXML
    private ComboBox<String> moduleInput;

    @FXML
    private TableView<Absence> studentTable;

    @FXML
    private TableColumn<Etudiant, String> filiereColumn;

    @FXML
    private TableView<Etudiant> allStudentsTable;

    @FXML
    private TableColumn<Etudiant, String> allStudNameCol;

    @FXML
    private TableColumn<Etudiant, String> allStudClassCol;

    @FXML
    private TableColumn<Absence, String> studentColumn;
    @FXML
    private TableColumn<Absence, String> ModuleColumn;

    @FXML
    private TableColumn<Absence, String> dateColumn;

    @FXML
    TextField studentInput;

    @FXML
    private DatePicker dateInput;

    private int userId;

    @SuppressWarnings("unchecked")
    @FXML

    public void initialize() {
        showAbs();
        dateInput.setValue(LocalDate.now());
        ObservableList<Etudiant> students = FXCollections.observableArrayList();

        studentColumn.setCellValueFactory(new PropertyValueFactory<>("idAbsence"));
        ModuleColumn.setCellValueFactory(new PropertyValueFactory<>("module"));
        dateColumn.setCellValueFactory(new PropertyValueFactory<>("date"));

        String[] heures = { "9:00->10:30", "10:30->12:15", "14:30->16:00",
                "16:15->17:45" };

        ObservableList<String> heuresList = FXCollections.observableArrayList(heures);

        // Set the items in the ComboBox
        timeDropdown.setItems(heuresList);

        timeDropdown.getSelectionModel().selectFirst();
        sidebarTreeView.setPrefHeight(700);
        sidebarTreeView.setMaxWidth(350);
        sidebarTreeView.setPadding(new Insets(10));
        // Create the root item
        TreeItem<String> rootItem = new TreeItem<>("Formations");
        rootItem.setExpanded(true);

        List<Formation> formations = FormationDB.getFormations();
        for (Formation f : formations) {
            String id = f.getIdFormation();
            TreeItem<String> treeItem = new TreeItem<>(id);
            List<Classe> classes = ClasseDB.getClasses(id);
            for (Classe c : classes) {
                TreeItem<String> classItem = new TreeItem<>(c.getIdClasse());
                treeItem.getChildren().add(classItem);
            }

            rootItem.getChildren().addAll(treeItem);

            sidebarTreeView.setRoot(rootItem);
            sidebarTreeView.setShowRoot(false);
        }

        allStudentsTable.getSelectionModel().selectedItemProperty().addListener((obs,
                oldSelection, newSelection) -> {
            if (newSelection != null) {
                studentInput.setText(newSelection.getNom() + " " + newSelection.getPrenom());

            }
        });

        sidebarTreeView.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {

            if (newSelection != null && newSelection.getParent() != rootItem) {
                students.clear();
                moduleInput.getItems().clear();

                String selectedValue = newSelection.getValue();
                List<Etudiant> etudiants = EtudiantDB.getEtudiant2(selectedValue);
                students.addAll(etudiants);

                List<Modules> modules = ModuleDB.getModules(selectedValue);
                for (Modules m : modules) {
                    moduleInput.getItems().add(m.toString());
                }
                moduleInput.getSelectionModel().selectFirst();

                allStudNameCol.setCellValueFactory(cellData -> {
                    Etudiant etudiant = cellData.getValue();
                    String fullName = etudiant.getNom() + " " + etudiant.getPrenom();
                    return new ReadOnlyStringWrapper(fullName);
                });
                allStudClassCol.setCellValueFactory(new PropertyValueFactory<>("classe"));

                allStudentsTable.setItems(students);
            }
        });

        
    }

    public void setUserId(int userId) {
        this.userId = userId;

    }

    @FXML
    void deconnectUser(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("../fxmlDocs/Login.fxml"));
        Scene login = new Scene(root);
        login.getStylesheets().add(getClass().getResource("../style.css").toExternalForm());
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(login);
        stage.show();

    }

    @FXML
    void addAbsence(ActionEvent event) throws IOException {
        if (studentInput.getText().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erreur");
            alert.setContentText("Veuillez selectionner un etudiant");
            alert.showAndWait();
            return;
        }else if( moduleInput.getSelectionModel().getSelectedItem() == null){
            
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erreur");
            alert.setContentText("Veuillez selectionner un module");
            alert.showAndWait();
            return;
        }else{
        
        String nom = studentInput.getText().split(" ")[0];

        String prenom = studentInput.getText().split(" ")[1];
        int etudiantId = EtudiantDB.getEtudiantID(nom, prenom);

        String module = moduleInput.getSelectionModel().getSelectedItem();
        String heure = timeDropdown.getSelectionModel().getSelectedItem();
        LocalDate date = dateInput.getValue();
        try {
            boolean check = AbsenceBD.addAbsence(date, etudiantId, module, heure, userId);
            if (check) {
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                showAbs();
                alert.setTitle("Information");
                alert.setContentText("Absence ajoutée avec succès");
                alert.showAndWait();
                moduleInput.getSelectionModel().selectFirst();

                studentInput.clear();
                dateInput.setValue(LocalDate.now());
                timeDropdown.getSelectionModel().selectFirst();
            } else {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Erreur");
                alert.setContentText("Erreur lors de l'ajout de l'absence");
                alert.showAndWait();
            }
        } catch (SQLException e) {

            e.printStackTrace();
        }
            
    }
    }

    @FXML

    void showAbs() {

        studentColumn.setCellValueFactory(cellData -> {
        Absence absence = cellData.getValue();
        String fullName = EtudiantDB.getFullName(absence.getEtudiant());
        return new SimpleStringProperty(fullName);
        });

        ModuleColumn.setCellValueFactory(new PropertyValueFactory<>("module"));
        dateColumn.setCellValueFactory(new PropertyValueFactory<>("date"));

       
        ObservableList<Absence> absences = FXCollections.observableArrayList();
        List<Absence> abs = AbsenceBD.getAbsenceList(userId);

        absences.addAll(abs); 
        studentTable.setItems(absences); 
    }

    @FXML
    void exportDataToExcel() {
    List<Absence> absences = AbsenceBD.getAbsenceList(userId);
    ExcelExporter exporter = new ExcelExporter();
   
DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
String formattedDate = dateInput.getValue().format(formatter);
String filePath = "/Users/ChaymaeAzzi/Downloads/absences_" + formattedDate + ".xlsx";

exporter.exportToExcel(absences, filePath);
Alert alert = new Alert(Alert.AlertType.INFORMATION);
    alert.setTitle("SUCCESS");
    alert.setContentText("Fichier EXCEL telechargé avec succès");
    alert.showAndWait();
}


}
