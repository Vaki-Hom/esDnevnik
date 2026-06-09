package me.varvara.esdnevnik.ui.controller;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;
import me.varvara.esdnevnik.model.*;

import java.awt.*;
import java.io.File;
import java.io.IOException;

public class LoginController {

    @FXML
    private TextField txfUsername;
    @FXML
    private PasswordField pwfPassword;
    @FXML
    private Label lblMessage;

    @FXML
    private void exit() {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Exit");
        alert.setHeaderText("Da li ste sigurni da želite da izadjete?");
        alert.showAndWait();

        if (alert.getResult() != ButtonType.OK) {
            return;
        }

        Platform.exit();
    }

    @FXML
    void help() {
        File chmFile = new File("help.chm");

        if (!chmFile.exists()) {
            System.out.println("File not found");
            return;
        }

        try {
            String absolutePath = chmFile.getAbsolutePath();

            new ProcessBuilder("cmd", "/c", "start", "", absolutePath).start();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void login() throws IOException {
        String username = txfUsername.getText();
        String password = pwfPassword.getText();

        User user = Database.findByUsername(txfUsername.getText());
        if (username.isEmpty() || password.isEmpty()) {
            lblMessage.setText("Unesite korisničko ime i lozinku");
            return;
        }
        if (user == null || !user.getPassword().equals(password)) {
            lblMessage.setText("Pogrešno korisničko ime i/ili lozinku");
            return;
        }

        Database.loggedIn = user;

        Stage stage = (Stage) txfUsername.getScene().getWindow();
        switch (user) {
            case Admin _ -> stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/me/varvara/esdnevnik/ui/view/admin/admin.fxml"))));
            case Professor _ -> stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/me/varvara/esdnevnik/ui/view/professor/professor.fxml"))));
            case Parent _ -> stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/me/varvara/esdnevnik/ui/view/parent/parent.fxml"))));
            case Student _ -> stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/me/varvara/esdnevnik/ui/view/student/student.fxml"))));
            default -> {}
        }
    }

    @FXML
    void forgotPassword(MouseEvent event) throws IOException {
        Stage stage = (Stage) txfUsername.getScene().getWindow();
        stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/me/varvara/esdnevnik/ui/view/forgot-password.fxml"))));
    }

}
