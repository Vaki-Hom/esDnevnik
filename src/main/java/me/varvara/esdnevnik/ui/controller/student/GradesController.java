package me.varvara.esdnevnik.ui.controller.student;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import me.varvara.esdnevnik.model.*;

import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class GradesController implements Initializable {

    @FXML
    private TableColumn<StudentGradeTable, String> tbcKontrolni;
    @FXML
    private TableColumn<StudentGradeTable, String> tbcOdgovaranje;
    @FXML
    private TableColumn<StudentGradeTable, String> tbcPismeni;
    @FXML
    private TableColumn<StudentGradeTable, Subject> tbcSubject;
    @FXML
    private TableColumn<StudentGradeTable, String> tbcZakljucna;
    @FXML
    private TableColumn<StudentGradeTable, String> tbcAktivnost;
    @FXML
    private TableView<StudentGradeTable> tblGrades;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        Student student = ((Student) Database.loggedIn);
        ArrayList<Subject> subjects = new ArrayList<>();

        ArrayList<StudentGradeTable> data = new ArrayList<>();
        for(Grade grade : student.getGrades()) {
            if(!subjects.contains(grade.getSubject())) {
                data.add(
                        new StudentGradeTable(student, grade.getSubject())
                );
                subjects.add(grade.getSubject());
            }
        }

        tblGrades.setItems(FXCollections.observableArrayList(data));

        tbcKontrolni.setCellValueFactory(new PropertyValueFactory<>("kontrolni"));
        tbcOdgovaranje.setCellValueFactory(new PropertyValueFactory<>("odgovaranje"));
        tbcPismeni.setCellValueFactory(new PropertyValueFactory<>("pismeni"));
        tbcZakljucna.setCellValueFactory(new PropertyValueFactory<>("zakljucna"));
        tbcAktivnost.setCellValueFactory(new PropertyValueFactory<>("aktivnost"));
        tbcSubject.setCellValueFactory(new PropertyValueFactory<>("subject"));
    }

}
