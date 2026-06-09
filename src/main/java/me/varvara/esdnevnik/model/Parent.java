package me.varvara.esdnevnik.model;

import java.util.ArrayList;

public class Parent extends User {

    private ArrayList<User> students;

    public Parent(String username, String password, String firstName, String lastName, String email, String phone, ArrayList<User> students) {
        super(username, password, firstName, lastName, email, phone);
        this.students = students;
    }

    public ArrayList<User> getStudents() {
        return students;
    }

    public void setStudents(ArrayList<User> students) {
        this.students = students;
    }

}
