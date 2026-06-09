package me.varvara.esdnevnik.model;

import java.util.ArrayList;

public class Professor extends User {

    private ArrayList<Subject> subjects;
    private Notes notes;
    private ArrayList<Grade> grades;

    public Professor(String username, String password, String firstName, String lastName, String email,
                     String phone, ArrayList<Subject> subjects, Notes notes, ArrayList<Grade> grades) {
        super(username, password, firstName, lastName, email, phone);
        this.subjects = subjects;
        this.notes = notes;
        this.grades = grades;
    }

    public ArrayList<Subject> getSubjects() {
        return subjects;
    }

    public void setSubjects(ArrayList<Subject> subjects) {
        this.subjects = subjects;
    }

    public Notes getNotes() {
        return notes;
    }

    public void setNotes(Notes notes) {
        this.notes = notes;
    }

    public ArrayList<Grade> getGrades() {
        return grades;
    }

    public void setGrades(ArrayList<Grade> grades) {
        this.grades = grades;
    }

}
