package me.varvara.esdnevnik.model;

import java.util.Date;

public class NoteEntry {

    private String text;
    private Date timestamp;
    private User student;
    private NoteType type;

    public NoteEntry(String text, Date timestamp, User student, NoteType type) {
        this.text = text;
        this.timestamp = timestamp;
        this.student = student;
        this.type = type;
        ((Student) student).getNotes().add(this);
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public Date getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Date timestamp) {
        this.timestamp = timestamp;
    }

    public Student getStudent() {
        return (Student) student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public NoteType getType() {
        return type;
    }

    public void setType(NoteType type) {
        this.type = type;
    }

}
