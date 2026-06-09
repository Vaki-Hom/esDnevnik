package me.varvara.esdnevnik.ui.controller.professor;

import javafx.collections.FXCollections;
import javafx.collections.transformation.FilteredList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.chart.PieChart;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import me.varvara.esdnevnik.model.*;

import java.net.URL;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.ResourceBundle;
import java.util.stream.Collectors;

public class StudentController implements Initializable {

    // Select student
    @FXML
    private ChoiceBox<SchoolClass> cmbClass;
    @FXML
    private TextField txfSearch;
    @FXML
    private ListView<Student> lstStudents;

    // Student info
    @FXML
    private Label lblSEmail;
    @FXML
    private Label lblSName;
    @FXML
    private Label lblSPhone;
    // Parent info
    @FXML
    private Label lblPEmail;
    @FXML
    private Label lblPName;
    @FXML
    private Label lblPPhone;

    // Add grade
    @FXML
    private ChoiceBox<Subject> cmbSubject;
    @FXML
    private ChoiceBox<String> cmbType;
    @FXML
    private ChoiceBox<String> cmbGrade;
    @FXML
    private TextArea txaMessage;

    // Grades
    @FXML
    private ChoiceBox<Subject> cmbSubject2;
    @FXML
    private TextField txfKontrolni;
    @FXML
    private TextField txfOdgovaranje;
    @FXML
    private TextField txfAktivnost;
    @FXML
    private TextField txfPismeni;
    @FXML
    private TextField txfZakljucna;

    // Add note
    @FXML
    private ToggleGroup noteType;
    @FXML
    private TextArea txaNote;

    // Public notes
    @FXML
    private TableColumn<NoteEntry, Student> tbcJUcenik;
    @FXML
    private TableColumn<NoteEntry, String> tbcJText;
    @FXML
    private TableView<NoteEntry> tblJavne;

    // Private notes
    @FXML
    private TableColumn<NoteEntry, Student> tbcPUcenik;
    @FXML
    private TableColumn<NoteEntry, String> tbcPText;
    @FXML
    private TableView<NoteEntry> tblPrivatne;

    ArrayList<SchoolClass> classes;
    ArrayList<Student> students;
    FilteredList<Student> filteredStudents;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        tbcJUcenik.setCellValueFactory(new PropertyValueFactory<>("student"));
        tbcJText.setCellValueFactory(new PropertyValueFactory<>("text"));
        tbcPUcenik.setCellValueFactory(new PropertyValueFactory<>("student"));
        tbcPText.setCellValueFactory(new PropertyValueFactory<>("text"));

        classes = new ArrayList<>();
        for(Subject subject : ((Professor) Database.loggedIn).getSubjects()) {
            for(SchoolClass schoolClass : subject.getClasses()) {
                if(!classes.contains(schoolClass))
                    classes.add(schoolClass);
            }
        }
        students = new ArrayList<>();
        for(SchoolClass schoolClass : classes) {
            for (Student student : schoolClass.getStudents()) {
                if(!students.contains(student))
                    students.add(student);
            }
        }

        filteredStudents = new FilteredList<>(FXCollections.observableArrayList(students), p -> true);
        cmbClass.setItems(FXCollections.observableArrayList(classes));
        lstStudents.setItems(filteredStudents);

        txfSearch.textProperty().addListener((_, _, newValue) -> {
            filteredStudents.setPredicate(item -> {
                if (newValue == null || newValue.isEmpty()) {
                    return cmbClass.getSelectionModel().getSelectedItem().getGeneration() == item.getSchoolClass().getGeneration()
                            && cmbClass.getSelectionModel().getSelectedItem().getIdentifier().equals(item.getSchoolClass().getIdentifier());
                }

                String lowerCaseFilter = newValue.toLowerCase();
                String name = item.getFirstName() + " " + item.getLastName();
                return name.toLowerCase().contains(lowerCaseFilter)
                        && cmbClass.getSelectionModel().getSelectedItem().getGeneration() == item.getSchoolClass().getGeneration()
                        && cmbClass.getSelectionModel().getSelectedItem().getIdentifier().equals(item.getSchoolClass().getIdentifier());
            });
        });

        cmbClass.getSelectionModel().selectedItemProperty().addListener((_, _, newValue) -> {
            filteredStudents.setPredicate(item -> {
                if (newValue == null ) {
                    String lowerCaseFilter = txfSearch.getText().toLowerCase();
                    String name = item.getFirstName() + " " + item.getLastName();
                    return name.toLowerCase().contains(lowerCaseFilter);
                }

                String lowerCaseFilter = txfSearch.getText().toLowerCase();
                String name = item.getFirstName() + " " + item.getLastName();
                return name.toLowerCase().contains(lowerCaseFilter)
                        && cmbClass.getSelectionModel().getSelectedItem().getGeneration() == item.getSchoolClass().getGeneration()
                        && cmbClass.getSelectionModel().getSelectedItem().getIdentifier().equals(item.getSchoolClass().getIdentifier());
            });
        });

        cmbGrade.setItems(FXCollections.observableArrayList(List.of("1", "2", "3", "4", "5")));
        cmbType.setItems(FXCollections.observableArrayList(List.of("Kontrolni", "Odgovaranje", "Aktivnost", "Pismeni")));

        refreshStudentData();

        lstStudents.getSelectionModel().selectedItemProperty().addListener((_, _, _) -> refreshStudentData());
        cmbSubject2.getSelectionModel().selectedItemProperty().addListener((_, _, _) -> refreshGrades());
    }

    private void refreshStudentData() {
        Student student = lstStudents.getSelectionModel().getSelectedItem();
        if(student == null) {
            lblSName.setText("");
            lblSEmail.setText("");
            lblSPhone.setText("");

            lblPName.setText("");
            lblPEmail.setText("");
            lblPPhone.setText("");

            tblJavne.setItems(FXCollections.observableArrayList());
            tblPrivatne.setItems(FXCollections.observableArrayList());
            txaNote.setText("");

            cmbSubject.setItems(FXCollections.observableArrayList());
            cmbSubject2.setItems(FXCollections.observableArrayList());

            txfAktivnost.setText("");
            txfKontrolni.setText("");
            txfOdgovaranje.setText("");
            txfPismeni.setText("");
            txfZakljucna.setText("");
            return;
        }
        lblSName.setText(student.getFullname());
        lblSEmail.setText(student.getEmail());
        lblSPhone.setText(student.getPhone());
        lblPName.setText(student.getParents().getFirst().getFullname());
        lblPEmail.setText(student.getParents().getFirst().getEmail());
        lblPPhone.setText(student.getParents().getFirst().getPhone());

        cmbSubject.setItems(FXCollections.observableArrayList(((Professor) Database.loggedIn).getSubjects()));
        cmbSubject2.setItems(FXCollections.observableArrayList(((Professor) Database.loggedIn).getSubjects()));

        tblJavne.setItems(FXCollections.observableArrayList(
                student.getNotes().stream().filter(noteEntry -> noteEntry.getType().equals(NoteType.PUBLIC)).collect(Collectors.toList())
        ));
        tblPrivatne.setItems(FXCollections.observableArrayList(
                student.getNotes().stream().filter(noteEntry -> noteEntry.getType().equals(NoteType.PRIVATE)).collect(Collectors.toList())
        ));

        cmbType.getSelectionModel().clearSelection();
        cmbGrade.getSelectionModel().clearSelection();
        noteType.selectToggle(null);
        txaNote.setText("");

        refreshGrades();
    }

    public void refreshGrades() {
        Student student = lstStudents.getSelectionModel().getSelectedItem();
        txfAktivnost.setText(student.getGrades().stream().filter(grade -> grade.getType().equals("Aktivnost") && grade.getSubject().equals(cmbSubject2.getSelectionModel().getSelectedItem())).map(Grade::getStringGrade).collect(Collectors.joining(", ")));
        txfKontrolni.setText(student.getGrades().stream().filter(grade -> grade.getType().equals("Kontrolni") && grade.getSubject().equals(cmbSubject2.getSelectionModel().getSelectedItem())).map(Grade::getStringGrade).collect(Collectors.joining(", ")));
        txfOdgovaranje.setText(student.getGrades().stream().filter(grade -> grade.getType().equals("Odgovaranje") && grade.getSubject().equals(cmbSubject2.getSelectionModel().getSelectedItem())).map(Grade::getStringGrade).collect(Collectors.joining(", ")));
        txfPismeni.setText(student.getGrades().stream().filter(grade -> grade.getType().equals("Pismeni") && grade.getSubject().equals(cmbSubject2.getSelectionModel().getSelectedItem())).map(Grade::getStringGrade).collect(Collectors.joining(", ")));
        double finalGrade = Math.round((double) student.getGrades().stream().filter(grade -> grade.getSubject().equals(cmbSubject2.getSelectionModel().getSelectedItem())).mapToInt(Grade::getGrade).sum() / student.getGrades().stream().filter(grade -> grade.getSubject().equals(cmbSubject2.getSelectionModel().getSelectedItem())).count());
        txfZakljucna.setText(String.valueOf(finalGrade));
        tblJavne.setItems(FXCollections.observableArrayList(
                student.getNotes().stream().filter(noteEntry -> noteEntry.getType().equals(NoteType.PUBLIC)).collect(Collectors.toList())
        ));
        tblPrivatne.setItems(FXCollections.observableArrayList(
                student.getNotes().stream().filter(noteEntry -> noteEntry.getType().equals(NoteType.PRIVATE)).collect(Collectors.toList())
        ));
    }

    @FXML
    void saveGrade(ActionEvent event) {
        if(
                cmbSubject.getSelectionModel().getSelectedItem() == null
                || cmbType.getSelectionModel().getSelectedItem() == null
                || cmbGrade.getSelectionModel().getSelectedItem() == null
                || txaMessage.getText().isEmpty()
        ) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setHeaderText("Sva polja moraju biti popunjena!");
            alert.show();
            return;
        }
        System.out.println(cmbSubject.getSelectionModel().getSelectedItem() == null);
        System.out.println(cmbType.getSelectionModel().getSelectedItem() == null);
        System.out.println(cmbGrade.getSelectionModel().getSelectedItem() == null);
        System.out.println(txaMessage.getText());
        new Grade(
                Integer.parseInt(cmbGrade.getSelectionModel().getSelectedItem()),
                cmbType.getSelectionModel().getSelectedItem(),
                cmbSubject.getSelectionModel().getSelectedItem(),
                txaMessage.getText(),
                (Professor) Database.loggedIn,
                lstStudents.getSelectionModel().getSelectedItem()
        );
        refreshGrades();
    }

    @FXML
    void saveNote(ActionEvent event) {
        if (lstStudents.getSelectionModel().getSelectedItem() == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setHeaderText("Izaberite učenika!");
            alert.show();
            return;
        }
        if (noteType.getSelectedToggle() == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setHeaderText("Izaberite tip beleške!");
            alert.show();
            return;
        }

        if (txaNote.getText().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setHeaderText("Unesite tekst beleške");
            alert.show();
            return;
        }

        NoteEntry noteEntry = null;
        if (((RadioButton) noteType.getSelectedToggle()).getText().equals("Javna")) {
            noteEntry = new NoteEntry(txaNote.getText(), new Date(), lstStudents.getSelectionModel().getSelectedItem(), NoteType.PUBLIC);
        } else if (((RadioButton) noteType.getSelectedToggle()).getText().equals("Privatna")) {
            noteEntry = new NoteEntry(txaNote.getText(), new Date(), lstStudents.getSelectionModel().getSelectedItem(), NoteType.PRIVATE);
        }
        ((Professor) Database.loggedIn).getNotes().getEntries().add(noteEntry);
        refreshGrades();
    }

}
