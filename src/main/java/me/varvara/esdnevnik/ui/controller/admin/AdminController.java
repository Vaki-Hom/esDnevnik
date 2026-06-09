package me.varvara.esdnevnik.ui.controller.admin;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.Optional;
import java.util.ResourceBundle;

public class AdminController implements Initializable {

    @FXML
    private Button btnHome;
    @FXML
    private Button btnUsers;
    @FXML
    private AnchorPane mainWindow;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        try {
            mainWindow.getChildren().add(FXMLLoader.load(getClass().getResource("/me/varvara/esdnevnik/ui/view/admin/home.fxml")));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    void home(ActionEvent event) throws IOException {
        mainWindow.getChildren().clear();
        mainWindow.getChildren().add(FXMLLoader.load(getClass().getResource("/me/varvara/esdnevnik/ui/view/admin/home.fxml")));
        btnHome.setDisable(true);
        btnUsers.setDisable(false);
    }

    @FXML
    void logout(ActionEvent event) throws IOException {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Potvrda radnje");
        alert.setHeaderText("Da li želite da se izlogujete?");
        Optional<ButtonType> result = alert.showAndWait();

        if (result.isPresent() && result.get() == ButtonType.OK) {
            ((Stage) mainWindow.getScene().getWindow()).setScene(new Scene(FXMLLoader.load(getClass().getResource("/me/varvara/esdnevnik/ui/view/login.fxml"))));
        }
    }

    @FXML
    void users(ActionEvent event) throws IOException {
        mainWindow.getChildren().clear();
        mainWindow.getChildren().add(FXMLLoader.load(getClass().getResource("/me/varvara/esdnevnik/ui/view/admin/users.fxml")));
        btnHome.setDisable(false);
        btnUsers.setDisable(true);
    }

}
