module me.varvara.esdnevnik {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires java.desktop;


    opens me.varvara.esdnevnik to javafx.fxml;
    exports me.varvara.esdnevnik;
    exports me.varvara.esdnevnik.ui.controller;
    opens me.varvara.esdnevnik.ui.controller to javafx.fxml;
    exports me.varvara.esdnevnik.ui;
    opens me.varvara.esdnevnik.ui to javafx.fxml;
    exports me.varvara.esdnevnik.ui.controller.admin;
    exports me.varvara.esdnevnik.ui.controller.student;
    exports me.varvara.esdnevnik.ui.controller.professor;
    opens me.varvara.esdnevnik.ui.controller.student to javafx.fxml;
    opens me.varvara.esdnevnik.ui.controller.admin to javafx.fxml;
    opens me.varvara.esdnevnik.ui.controller.professor to javafx.fxml;
    opens me.varvara.esdnevnik.model.timetable to javafx.base;
    opens me.varvara.esdnevnik.model to javafx.base;
}