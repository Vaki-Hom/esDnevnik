package me.varvara.esdnevnik.model.timetable;

import me.varvara.esdnevnik.model.*;

import java.util.ArrayList;
import java.util.List;

public class TimeTable {

    private ArrayList<TimeTableEntry> entries;

    public TimeTable() {
        this.entries = new ArrayList<>();
    }

    public TimeTable(ArrayList<TimeTableEntry> entries) {
        this.entries = entries;
    }

    public ArrayList<TimeTableEntry> getEntries() {
        return entries;
    }

    public void setEntries(ArrayList<TimeTableEntry> entries) {
        this.entries = entries;
    }

    public void addEntry(int day, String time, String classroom, Professor professor, Subject subject, SchoolClass schoolClass) {
        entries.add(new TimeTableEntry(day, time, classroom, professor, subject, schoolClass));
    }

    public static DayTableLine find(int day, User user) {
        ArrayList<TimeTableEntry> dayList = new ArrayList<>();
        for(int i = 0; i < 7; i++)
            dayList.add(null);
        switch(user) {
            case Student student -> {
                for(TimeTableEntry temp : Database.timeTable.getEntries()) {
                    if(temp.getDay() == day && temp.getSchoolClass().equals(student.getSchoolClass())) {
                        dayList.set(Integer.parseInt(temp.getTime()) - 1, temp);
                    }
                }
            }
            case Professor professor -> {
                for(TimeTableEntry temp : Database.timeTable.getEntries()) {
                    if(temp.getDay() == day && temp.getProfessor().equals(professor)) {
                        dayList.set(Integer.parseInt(temp.getTime()) - 1, temp);
                    }
                }
            }
            default -> throw new IllegalStateException("Unexpected value: " + user);
        }
        return new DayTableLine(dayList);
    }

}
