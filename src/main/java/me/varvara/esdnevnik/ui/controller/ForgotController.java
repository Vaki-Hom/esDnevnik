package me.varvara.esdnevnik.ui.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class ForgotController {

    @FXML
    private TextField txfEmail;
    @FXML
    private Label lblMessage;

    @FXML
    void backToLogin(ActionEvent event) throws IOException {
        ((Stage) txfEmail.getScene().getWindow()).setScene(new Scene(FXMLLoader.load(getClass().getResource("/me/varvara/esdnevnik/ui/view/login.fxml"))));
    }

    @FXML
    void reset(ActionEvent event) throws IOException {
        if (!txfEmail.getText().matches("^[\\w-\\\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$")) {
            lblMessage.setText("Unesite validnu email adresu");
            return;
        }
        ((Stage) txfEmail.getScene().getWindow()).setScene(new Scene(FXMLLoader.load(getClass().getResource("/me/varvara/esdnevnik/ui/view/reset-confirmation.fxml"))));
    }

}
