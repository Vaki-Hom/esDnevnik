package me.varvara.esdnevnik.ui;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class DnevnikApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(DnevnikApplication.class.getResource("/me/varvara/esdnevnik/ui/view/login.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("esDnevnik");
        stage.setResizable(false);
        stage.setScene(scene);
        stage.show();
    }
}
