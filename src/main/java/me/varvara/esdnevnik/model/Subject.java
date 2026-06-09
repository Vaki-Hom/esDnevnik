package me.varvara.esdnevnik.model;

import java.util.ArrayList;

public class Subject {

    private String name;

    private ArrayList<Professor> professors;
    private ArrayList<SchoolClass> classes;

    public Subject(String name, ArrayList<Professor> professors, ArrayList<SchoolClass> classes) {
        this.name = name;
        this.professors = professors;
        this.classes = classes;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public ArrayList<Professor> getProfessors() {
        return professors;
    }

    public void setProfessors(ArrayList<Professor> professors) {
        this.professors = professors;
    }

    public ArrayList<SchoolClass> getClasses() {
        return classes;
    }

    public void setClasses(ArrayList<SchoolClass> classes) {
        this.classes = classes;
    }

    @Override
    public String toString() {
        return name;
    }

}
