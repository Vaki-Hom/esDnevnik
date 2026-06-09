package me.varvara.esdnevnik.model.timetable;

import me.varvara.esdnevnik.model.Professor;
import me.varvara.esdnevnik.model.Student;

import java.util.ArrayList;

public class DayTableLine {

    private ArrayList<TimeTableEntry> day;
    public TimeTableEntry lecture1;
    public TimeTableEntry lecture2;
    public TimeTableEntry lecture3;
    public TimeTableEntry lecture4;
    public TimeTableEntry lecture5;
    public TimeTableEntry lecture6;
    public TimeTableEntry lecture7;

    public DayTableLine(ArrayList<TimeTableEntry> day) {
        this.day = day;
        lecture1 = day.get(0);
        lecture2 = day.get(1);
        lecture3 = day.get(2);
        lecture4 = day.get(3);
        lecture5 = day.get(4);
        lecture6 = day.get(5);
        lecture7 = day.get(6);
    }

    public ArrayList<TimeTableEntry> getDay() {
        return day;
    }

    public void setDay(ArrayList<TimeTableEntry> day) {
        this.day = day;
    }

    public static ArrayList<DayTableLine> generateStudentTimeTable(Student student) {
        ArrayList<DayTableLine> week = new ArrayList<>();
        for(int i = 1; i <= 5; i++) {
            DayTableLine day = TimeTable.find(i, student);
            week.add(day);
        }
        return week;
    }

    public static ArrayList<DayTableLine> generateProfessorTimeTable(Professor professor) {
        ArrayList<DayTableLine> week = new ArrayList<>();
        for(int i = 1; i <= 5; i++) {
            DayTableLine day = TimeTable.find(i, professor);
            week.add(day);
        }
        return week;
    }

    public TimeTableEntry getLecture1() {
        return lecture1;
    }

    public TimeTableEntry getLecture2() {
        return lecture2;
    }

    public TimeTableEntry getLecture3() {
        return lecture3;
    }

    public TimeTableEntry getLecture4() {
        return lecture4;
    }

    public TimeTableEntry getLecture5() {
        return lecture5;
    }

    public TimeTableEntry getLecture6() {
        return lecture6;
    }

    public TimeTableEntry getLecture7() {
        return lecture7;
    }

    @Override
    public String toString() {
        return day.toString();
    }

}
