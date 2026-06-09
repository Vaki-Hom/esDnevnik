package me.varvara.esdnevnik.ui.controller.admin;

import javafx.collections.FXCollections;
import javafx.collections.ObservableArray;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import me.varvara.esdnevnik.model.Admin;
import me.varvara.esdnevnik.model.Database;
import me.varvara.esdnevnik.model.User;

import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.ResourceBundle;
import java.util.stream.Collectors;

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
    private TableColumn<User, String> tbcEmail;
    @FXML
    private TableColumn<User, String> tbcFullname;
    @FXML
    private TableColumn<User, String> tbcPhone;
    @FXML
    private TableColumn<User, String> tbcUsername;
    @FXML
    private TableView<User> tblusers;
    @FXML
    private TextField txfSearch;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        User admin = Database.loggedIn;
        lblName.setText(admin.getFirstName() + " " + admin.getLastName());
        lblEmail.setText(admin.getEmail());
        lblPhone.setText(admin.getPhone());
        lblDate.setText(new SimpleDateFormat("dd/MM/yyyy").format(new Date()));

        tbcUsername.setCellValueFactory(new PropertyValueFactory<>("username"));
        tbcFullname.setCellValueFactory(new PropertyValueFactory<>("fullname"));
        tbcEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        tbcPhone.setCellValueFactory(new PropertyValueFactory<>("phone"));

        ObservableList<User> masterList = FXCollections.observableArrayList(Database.users.stream().filter(user -> !(user instanceof Admin)).toList());
        FilteredList<User> filteredList = new FilteredList<>(masterList, user -> true);

        tblusers.setItems(filteredList);

        txfSearch.textProperty().addListener((observable, oldValue, newValue) -> {
            filteredList.setPredicate(user -> {
                if(newValue == null || newValue.isEmpty()) {
                    return true;
                }
                return user.getFullname().toLowerCase().contains(newValue.toLowerCase());
            });
        });
    }

}
