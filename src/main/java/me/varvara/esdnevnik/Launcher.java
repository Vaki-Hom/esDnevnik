package me.varvara.esdnevnik;

import javafx.application.Application;
import me.varvara.esdnevnik.model.Database;
import me.varvara.esdnevnik.ui.DnevnikApplication;

public class Launcher {

    static void main(String[] args) {
        Database.populateDB();
        Application.launch(DnevnikApplication.class, args);
    }

}
