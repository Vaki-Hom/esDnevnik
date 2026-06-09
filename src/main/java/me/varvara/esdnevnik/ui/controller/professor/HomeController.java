package me.varvara.esdnevnik.ui.controller.professor;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import me.varvara.esdnevnik.model.Database;
import me.varvara.esdnevnik.model.Grade;
import me.varvara.esdnevnik.model.Professor;
import me.varvara.esdnevnik.model.Student;
import me.varvara.esdnevnik.model.timetable.DayTableLine;
import me.varvara.esdnevnik.model.timetable.TimeTableEntry;

import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.ResourceBundle;

public class HomeController implements Initializable {

    @FXML
    private Label lblDate;
    @FXML
    private Label lblEmail;
    @FXML
    private Label lblName;
    @FXML
    private Label lblPhone;

    @FXML
    private TableColumn<DayTableLine, TimeTableEntry> tbc1;
    @FXML
    private TableColumn<DayTableLine, TimeTableEntry> tbc2;
    @FXML
    private TableColumn<DayTableLine, TimeTableEntry> tbc3;
    @FXML
    private TableColumn<DayTableLine, TimeTableEntry> tbc4;
    @FXML
    private TableColumn<DayTableLine, TimeTableEntry> tbc5;
    @FXML
    private TableColumn<DayTableLine, TimeTableEntry> tbc6;
    @FXML
    private TableColumn<DayTableLine, TimeTableEntry> tbc7;
    @FXML
    private TableView<DayTableLine> tblTimetable;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        Professor professor = (Professor) Database.loggedIn;

        lblName.setText(professor.getFirstName() + " " + professor.getLastName());
        lblEmail.setText(professor.getEmail());
        lblPhone.setText(professor.getPhone());


        lblDate.setText(new SimpleDateFormat("dd/MM/yyyy").format(new Date()));

        tbc1.setCellValueFactory(new PropertyValueFactory<>("lecture1"));
        tbc2.setCellValueFactory(new PropertyValueFactory<>("lecture2"));
        tbc3.setCellValueFactory(new PropertyValueFactory<>("lecture3"));
        tbc4.setCellValueFactory(new PropertyValueFactory<>("lecture4"));
        tbc5.setCellValueFactory(new PropertyValueFactory<>("lecture5"));
        tbc6.setCellValueFactory(new PropertyValueFactory<>("lecture6"));
        tbc7.setCellValueFactory(new PropertyValueFactory<>("lecture7"));
        tblTimetable.setItems(FXCollections.observableArrayList(DayTableLine.generateProfessorTimeTable(professor)));
    }

}
