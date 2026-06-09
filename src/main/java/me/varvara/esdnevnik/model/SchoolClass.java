package me.varvara.esdnevnik.model;

import java.time.Year;
import java.util.ArrayList;

public class SchoolClass {

    private int generation;
    private String identifier;

    private Professor classTeacher;
    private ArrayList<Student> students;
    private ArrayList<Subject> subjects;

    public SchoolClass(int generation, String identifier, Professor classTeacher, ArrayList<Student> students, ArrayList<Subject> subjects) {
        this.generation = generation;
        this.identifier = identifier;
        this.classTeacher = classTeacher;
        this.students = students;
        this.subjects = subjects;
    }

    public int getGeneration() {
        return generation;
    }

    public void setGeneration(int generation) {
        this.generation = generation;
    }

    public String getIdentifier() {
        return identifier;
    }

    public void setIdentifier(String identifier) {
        this.identifier = identifier;
    }

    public Professor getClassTeacher() {
        return classTeacher;
    }

    public void setClassTeacher(Professor classTeacher) {
        this.classTeacher = classTeacher;
    }

    public ArrayList<Student> getStudents() {
        return students;
    }

    public void setStudents(ArrayList<Student> students) {
        this.students = students;
    }

    public ArrayList<Subject> getSubjects() {
        return subjects;
    }

    public void setSubjects(ArrayList<Subject> subjects) {
        this.subjects = subjects;
    }

    @Override
    public String toString() {
        return Year.now().getValue() - generation - 1 + "-" + identifier;
    }

}
