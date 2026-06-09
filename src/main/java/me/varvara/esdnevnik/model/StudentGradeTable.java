package me.varvara.esdnevnik.model;

import java.util.ArrayList;
import java.util.stream.Collectors;

public class StudentGradeTable {

    Subject subject;
    String kontrolni = "";
    String odgovaranje = "";
    String pismeni = "";
    String aktivnost = "";;
    String zakljucna;

    public StudentGradeTable(Student student, Subject subject) {
        ArrayList<Grade> grades = student.getGrades();
        ArrayList<Grade> filteredList = grades.stream()
                .filter(grade -> grade.getSubject().equals(subject))
                .collect(Collectors.toCollection(ArrayList::new));

        filteredList.stream().filter(grade -> grade.getType().equals("Kontrolni")).collect(Collectors.toCollection(ArrayList::new))
                .forEach(grade -> kontrolni = kontrolni.concat(grade.getGrade() + ", "));
        filteredList.stream().filter(grade -> grade.getType().equals("Odgovaranje")).collect(Collectors.toCollection(ArrayList::new))
                .forEach(grade -> odgovaranje = odgovaranje.concat(grade.getGrade() + ", "));
        filteredList.stream().filter(grade -> grade.getType().equals("Pismeni")).collect(Collectors.toCollection(ArrayList::new))
                .forEach(grade -> pismeni = pismeni.concat(grade.getGrade() + ", "));
        filteredList.stream().filter(grade -> grade.getType().equals("Aktivnost")).collect(Collectors.toCollection(ArrayList::new))
                .forEach(grade -> aktivnost = aktivnost.concat(grade.getGrade() + ", "));

        double average = 0;
        for (Grade grade : filteredList){
            average += grade.getGrade();
        }
        average = average / grades.size();
        zakljucna = String.valueOf(Math.round(average));

        this.subject = subject;
    }

    public Subject getSubject() {
        return subject;
    }

    public String getKontrolni() {
        return kontrolni;
    }

    public String getOdgovaranje() {
        return odgovaranje;
    }

    public String getPismeni() {
        return pismeni;
    }

    public String getAktivnost() {
        return aktivnost;
    }

    public String getZakljucna() {
        return zakljucna;
    }

}
