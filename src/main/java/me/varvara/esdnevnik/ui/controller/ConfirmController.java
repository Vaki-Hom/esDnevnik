package me.varvara.esdnevnik.ui.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.io.IOException;

public class ConfirmController {

    @FXML
    private Button btnBack;

    @FXML
    void backToLogin(ActionEvent event) throws IOException {
        ((Stage) btnBack.getScene().getWindow()).setScene(new Scene(FXMLLoader.load(getClass().getResource("/me/varvara/esdnevnik/ui/view/login.fxml"))));
    }

}
