package me.varvara.esdnevnik.ui.controller.admin;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import me.varvara.esdnevnik.model.*;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class UsersController implements Initializable {

    @FXML
    private ChoiceBox<SchoolClass> chbClass;
    @FXML
    private ChoiceBox<Subject> chbSubject;
    @FXML
    private ChoiceBox<String> chbType;
    @FXML
    private ListView<User> lstStudents;
    @FXML
    private PasswordField pwfEditPassword;
    @FXML
    private PasswordField pwfPassword;
    @FXML
    private TextField txfEditEmail;
    @FXML
    private TextField txfEditFirstname;
    @FXML
    private TextField txfEditLastname;
    @FXML
    private TextField txfEditPhone;
    @FXML
    private TextField txfEmail;
    @FXML
    private TextField txfFirstname;
    @FXML
    private TextField txfLastname;
    @FXML
    private TextField txfPhone;
    @FXML
    private TextField txfSearch;
    @FXML
    private TextField txfUsername;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        chbType.setItems(FXCollections.observableArrayList(List.of("Profesor", "Učenik")));

        ObservableList<User> masterList = FXCollections.observableArrayList(Database.users.stream().filter(user -> !(user instanceof Admin)).toList());
        FilteredList<User> filteredList = new FilteredList<>(masterList, user -> true);
        lstStudents.setItems(filteredList);
        txfSearch.textProperty().addListener((observable, oldValue, newValue) -> {
            filteredList.setPredicate(item -> {
                if (newValue == null || newValue.isEmpty()) {
                    return true;
                }

                String lowerCaseFilter = newValue.toLowerCase();
                String name = item.getFirstName() + " " + item.getLastName();
                return name.toLowerCase().contains(lowerCaseFilter);
            });
        });

        lstStudents.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if(newValue == null) {
                pwfEditPassword.setText("");
                txfEditFirstname.setText("");
                txfEditLastname.setText("");
                txfEditEmail.setText("");
                txfEditPhone.setText("");
                return;
            }
            pwfEditPassword.setText(newValue.getPassword());
            txfEditFirstname.setText(newValue.getFirstName());
            txfEditLastname.setText(newValue.getLastName());
            txfEditEmail.setText(newValue.getEmail());
            txfEditPhone.setText(newValue.getPhone());
        });

        chbClass.setItems(FXCollections.observableArrayList(Database.classes));
        chbSubject.setItems(FXCollections.observableArrayList(Database.subjects));

        chbType.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if(newValue.equals("Profesor")) {
                chbClass.setDisable(true);
                chbSubject.setDisable(false);
            }
            if (newValue.equals("Učenik")) {
                chbClass.setDisable(false);
                chbSubject.setDisable(true);
            }
            clearPlus();
        });

        chbType.getSelectionModel().selectFirst();
    }

    @FXML
    void add(ActionEvent event) {
        if(
          txfUsername.getText().isEmpty()
          || pwfPassword.getText().isEmpty()
          || txfFirstname.getText().isEmpty()
          || txfLastname.getText().isEmpty()
          || txfEmail.getText().isEmpty()
          || txfPhone.getText().isEmpty()
          || (chbClass.getSelectionModel().getSelectedItem() == null && !chbType.getSelectionModel().getSelectedItem().equals("Profesor"))
          || (chbSubject.getSelectionModel().getSelectedItem() == null && !chbType.getSelectionModel().getSelectedItem().equals("Učenik"))
        ) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Upozorenje");
            alert.setHeaderText("Sva polja moraju biti popunjena");
            alert.show();
            return;
        }
        if(!txfEmail.getText().matches("^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$")) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Upozorenje");
            alert.setHeaderText("Nevalidna email adresa");
            alert.show();
            return;
        }
        if(!txfPhone.getText().matches("^\\+[1-9]\\d{1,14}$")) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Upozorenje");
            alert.setHeaderText("Nevalidan broj telefona");
            alert.show();
            return;
        }
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setHeaderText("Da li ste sigurni da želite da dodate novog korisnika?");
        alert.showAndWait();
        if (alert.getResult() != ButtonType.OK) {
            return;
        }
        if (chbType.getSelectionModel().getSelectedItem().equals("Profesor")) {
            Professor user = new Professor(
              txfUsername.getText(),
              pwfPassword.getText(),
              txfFirstname.getText(),
              txfLastname.getText(),
              txfEmail.getText(),
              txfPhone.getText(),
              new ArrayList<>(List.of(chbSubject.getSelectionModel().getSelectedItem())),
              new Notes(),
              new ArrayList<>()
            );
            Database.users.add(user);
        }
        if (chbType.getSelectionModel().getSelectedItem().equals("Učenik")) {
            Student user = new Student(
              txfUsername.getText(),
              pwfPassword.getText(),
              txfFirstname.getText(),
              txfLastname.getText(),
              txfEmail.getText(),
              txfPhone.getText(),
              new ArrayList<>(),
              chbClass.getSelectionModel().getSelectedItem(),
              new ArrayList<>(),
              new ArrayList<>()
            );
            Database.users.add(user);
        }
        ObservableList<User> masterList = FXCollections.observableArrayList(Database.users.stream().filter(user -> !(user instanceof Admin)).toList());
        FilteredList<User> filteredList = new FilteredList<>(masterList, user -> true);
        lstStudents.setItems(filteredList);
    }

    @FXML
    void cancel(ActionEvent event) {
        lstStudents.getSelectionModel().clearSelection();
    }

    @FXML
    void clear() {
        chbType.getSelectionModel().clearSelection();
        clearPlus();
    }

    void clearPlus() {
        txfUsername.setText("");
        pwfPassword.setText("");
        txfFirstname.setText("");
        txfLastname.setText("");
        txfEmail.setText("");
        txfPhone.setText("");
        chbClass.getSelectionModel().clearSelection();
        chbSubject.getSelectionModel().clearSelection();
    }

    @FXML
    void commit(ActionEvent event) {
        if(lstStudents.getSelectionModel().getSelectedItem() == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setHeaderText("Sva polja moraju biti popunjena");
            alert.show();
            return;
        }

        if(
          pwfEditPassword.getText().isEmpty()
          || txfEditFirstname.getText().isEmpty()
          || txfEditLastname.getText().isEmpty()
          || txfEditEmail.getText().isEmpty()
          || txfEditPhone.getText().isEmpty()
        ) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setHeaderText("Izaberite korisnika za izmenu");
            alert.show();
            return;
        }

        if(!txfEditEmail.getText().matches("^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$")) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Upozorenje");
            alert.setHeaderText("Nevalidna email adresa");
            alert.show();
            return;
        }
        if(!txfEditPhone.getText().matches("^\\+[1-9]\\d{1,14}$")) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Upozorenje");
            alert.setHeaderText("Nevalidan broj telefona");
            alert.show();
            return;
        }

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setHeaderText("Da li ste sigurni da želite da izmenite podatke?");
        alert.showAndWait();
        if(alert.getResult() != ButtonType.OK) {
            return;
        }

        User user = lstStudents.getSelectionModel().getSelectedItem();
        user.setPassword(pwfEditPassword.getText());
        user.setFirstName(txfEditFirstname.getText());
        user.setLastName(txfEditLastname.getText());
        user.setEmail(txfEditEmail.getText());
        user.setPhone(txfEditPhone.getText());

        lstStudents.refresh();
    }

}
