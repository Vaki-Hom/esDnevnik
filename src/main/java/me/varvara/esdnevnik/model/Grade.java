package me.varvara.esdnevnik.model;

import java.util.Date;

public class Grade {

    private int grade;
    private String type;
    private Date date;
    private Subject subject;
    private String message;

    public Grade(int grade, String type, Subject subject, String message) {
        this.grade = grade;
        this.type = type;
        this.date = new Date();
        this.subject = subject;
        this.message = message;
    }

    public Grade(int grade, String type, Subject subject, String message, Professor professor, Student student) {
        this.grade = grade;
        this.type = type;
        this.date = new Date();
        this.subject = subject;
        this.message = message;
        professor.getGrades().add(this);
        student.getGrades().add(this);
    }

    public String getStringGrade() {
        return String.valueOf(grade);
    }

    public int getGrade() {
        return grade;
    }

    public void setGrade(int grade) {
        this.grade = grade;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public Subject getSubject() {
        return subject;
    }

    public void setSubject(Subject subject) {
        this.subject = subject;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

}
