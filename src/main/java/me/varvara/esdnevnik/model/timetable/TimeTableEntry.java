package me.varvara.esdnevnik.model.timetable;

import me.varvara.esdnevnik.model.Professor;
import me.varvara.esdnevnik.model.SchoolClass;
import me.varvara.esdnevnik.model.Subject;
import me.varvara.esdnevnik.model.User;

public class TimeTableEntry {

    private int day;
    private String time;
    private String classroom;

    private Professor professor;
    private Subject subject;
    private SchoolClass schoolClass;

    public TimeTableEntry(int day, String time, String classroom, Professor professor, Subject subject, SchoolClass schoolClass) {
        this.day = day;
        this.time = time;
        this.classroom = classroom;
        this.professor = professor;
        this.subject = subject;
        this.schoolClass = schoolClass;
    }

    public int getDay() {
        return day;
    }

    public void setDay(int day) {
        this.day = day;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getClassroom() {
        return classroom;
    }

    public void setClassroom(String classroom) {
        this.classroom = classroom;
    }

    public Professor getProfessor() {
        return professor;
    }

    public void setProfessor(Professor professor) {
        this.professor = professor;
    }

    public Subject getSubject() {
        return subject;
    }

    public void setSubject(Subject subject) {
        this.subject = subject;
    }

    public SchoolClass getSchoolClass() {
        return schoolClass;
    }

    public void setSchoolClass(SchoolClass schoolClass) {
        this.schoolClass = schoolClass;
    }

    @Override
    public String toString() {
        return "Ucionica: " + classroom + "\n"
                + "Nastavnik: " + professor.getFirstName() + " " + professor.getLastName() + "\n"
                + "Predmet: " + subject.getName() + "\n"
                + "Odeljenje: " + schoolClass;
    }

}
