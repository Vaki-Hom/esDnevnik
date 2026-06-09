package me.varvara.esdnevnik.ui.controller.student;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import me.varvara.esdnevnik.model.Database;
import me.varvara.esdnevnik.model.Grade;
import me.varvara.esdnevnik.model.Student;
import me.varvara.esdnevnik.model.timetable.DayTableLine;
import me.varvara.esdnevnik.model.timetable.TimeTable;
import me.varvara.esdnevnik.model.timetable.TimeTableEntry;

import java.net.URL;
import java.util.ResourceBundle;

public class HomeController implements Initializable {

    @FXML
    private Label lblAverage;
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
        Student student = (Student) Database.loggedIn;

        lblName.setText(student.getFirstName() + " " + student.getLastName());
        lblEmail.setText(student.getEmail());
        lblPhone.setText(student.getPhone());

        double average = 0;
        for(Grade grade : student.getGrades()) {
            average += grade.getGrade();
        }
        average /= student.getGrades().size();
        lblAverage.setText(String.format("%.2f", average));

        tbc1.setCellValueFactory(new PropertyValueFactory<>("lecture1"));
        tbc2.setCellValueFactory(new PropertyValueFactory<>("lecture2"));
        tbc3.setCellValueFactory(new PropertyValueFactory<>("lecture3"));
        tbc4.setCellValueFactory(new PropertyValueFactory<>("lecture4"));
        tbc5.setCellValueFactory(new PropertyValueFactory<>("lecture5"));
        tbc6.setCellValueFactory(new PropertyValueFactory<>("lecture6"));
        tbc7.setCellValueFactory(new PropertyValueFactory<>("lecture7"));
        tblTimetable.setItems(FXCollections.observableArrayList(DayTableLine.generateStudentTimeTable(student)));
    }

}
