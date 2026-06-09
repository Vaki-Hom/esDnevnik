package me.varvara.esdnevnik.model;

import java.util.ArrayList;

public class Student extends User {

    private ArrayList<User> parents;
    private SchoolClass schoolClass;
    private ArrayList<Grade> grades;
    private ArrayList<NoteEntry> notes;

    public Student(String username, String password, String firstName, String lastName, String email,
                   String phone, ArrayList<User> parents, SchoolClass schoolClass, ArrayList<Grade> grades, ArrayList<NoteEntry> notes) {
        super(username, password, firstName, lastName, email, phone);
        this.parents = parents;
        this.schoolClass = schoolClass;
        this.grades = grades;
        this.notes = notes;
    }

    public ArrayList<User> getParents() {
        return parents;
    }

    public void setParents(ArrayList<User> parents) {
        this.parents = parents;
    }

    public SchoolClass getSchoolClass() {
        return schoolClass;
    }

    public void setSchoolClass(SchoolClass schoolClass) {
        this.schoolClass = schoolClass;
    }

    public ArrayList<Grade> getGrades() {
        return grades;
    }

    public void setGrades(ArrayList<Grade> grades) {
        this.grades = grades;
    }

    public ArrayList<NoteEntry> getNotes() {
        return notes;
    }

    public void setNotes(ArrayList<NoteEntry> notes) {
        this.notes = notes;
    }

}
