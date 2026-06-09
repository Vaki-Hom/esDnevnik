package me.varvara.esdnevnik.model;

import me.varvara.esdnevnik.model.timetable.TimeTable;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Database {

    public static User loggedIn;

    public static ArrayList<User> users = new ArrayList<>();
    public static ArrayList<Subject> subjects = new ArrayList<>();
    public static ArrayList<SchoolClass> classes = new ArrayList<>();
    public static TimeTable timeTable = new TimeTable();

    public static void populateDB() {
        subjects.add(new Subject("Srpski", new ArrayList<>(), new ArrayList<>()));
        subjects.add(new Subject("Engleski", new ArrayList<>(), new ArrayList<>()));
        subjects.add(new Subject("Matematika", new ArrayList<>(), new ArrayList<>()));
        subjects.add(new Subject("Fizika", new ArrayList<>(), new ArrayList<>()));
        subjects.add(new Subject("Fizicko", new ArrayList<>(), new ArrayList<>()));

        classes.add(new SchoolClass(2017, "1", null, new ArrayList<>(), new ArrayList<>()));
        classes.add(new SchoolClass(2019, "1", null, new ArrayList<>(), new ArrayList<>()));
        subjects.forEach(subject -> {
            subject.getClasses().addAll(classes);
        });
        classes.get(0).getSubjects().addAll(subjects);
        classes.get(1).getSubjects().addAll(subjects);

        // Admin
        users.add(new Admin("admin1", "1234", "Admino", "Adminovic", "admin1@gmail.com", "+3816012345678"));
        users.add(new Admin("admin2", "1234", "Adminic", "Adminovicevic", "admin2@gmail.com", "+3816112345678"));

        // Parent
        users.add(new Parent("parent11", "1234", "Rodo", "Rodovic", "parent11@gmail.com", "+3816512345678", new ArrayList<>()));
        users.add(new Parent("parent12", "1234", "Rada", "Rodovic", "parent12@gmail.com", "+3816512345678", new ArrayList<>()));
        users.add(new Parent("parent2", "1234", "Radivoje", "Panic", "parent2@gmail.com", "+3816512345678", new ArrayList<>()));

        // Student
        users.add(new Student("student11", "1234", "Radoje", "Rodovic", "student11@gmail.com", "+3816512345678", new ArrayList<>(List.of(findByUsername("parent11"), findByUsername("parent12"))), classes.get(0), new ArrayList<>(), new ArrayList<>()));
        ((Parent) findByUsername("parent11")).getStudents().add(findByUsername("student11"));
        ((Parent) findByUsername("parent12")).getStudents().add(findByUsername("student11"));
        users.add(new Student("student12", "1234", "Dubravka", "Rodovic", "student12@gmail.com", "+3816512345678", new ArrayList<>(List.of(findByUsername("parent11"), findByUsername("parent12"))), classes.get(1), new ArrayList<>(), new ArrayList<>()));
        ((Parent) findByUsername("parent11")).getStudents().add(findByUsername("student12"));
        ((Parent) findByUsername("parent12")).getStudents().add(findByUsername("student12"));
        users.add(new Student("student2", "1234", "Dusan", "Panic", "student2@gmail.com", "+3816512345678", new ArrayList<>(List.of(findByUsername("parent2"))), classes.get(0), new ArrayList<>(), new ArrayList<>()));
        ((Parent) findByUsername("parent2")).getStudents().add(findByUsername("student2"));
        classes.get(0).getStudents().add((Student) findByUsername("student11"));
        classes.get(1).getStudents().add((Student) findByUsername("student12"));
        classes.get(0).getStudents().add((Student) findByUsername("student2"));

        // Professor
        users.add(new Professor("prof1", "1234", "Porofa", "Djordjevic", "prof1@gmail.com", "+3816212345678",
                new ArrayList<>(List.of(subjects.get(0))),
                new Notes(new ArrayList<>(List.of(
                        new NoteEntry("Ucenik odlicno saradjuje u grupama", new Date(), findByUsername("student2"), NoteType.PUBLIC),
                        new NoteEntry("Uceniku treba pomoc oko Present Simple", new Date(), findByUsername("student11"), NoteType.PRIVATE)))),
                new ArrayList<>()));
        users.add(new Professor("prof2", "1234", "Poraf", "Pavicevic", "prof2@gmail.com", "+3816312345678",
                new ArrayList<>(List.of(subjects.get(2))),
                new Notes(),
                new ArrayList<>()));
        users.add(new Professor("prof3", "1234", "Porifo", "Damjanic", "prof3@gmail.com", "+3816412345678",
                new ArrayList<>(List.of(subjects.get(4))),
                new Notes(),
                new ArrayList<>()));

        timeTable.addEntry(1, "1", "1", (Professor) findByUsername("prof1"), subjects.get(0), classes.get(0));
        timeTable.addEntry(1, "2", "1", (Professor) findByUsername("prof1"), subjects.get(0), classes.get(0));
        timeTable.addEntry(1, "3", "2", (Professor) findByUsername("prof2"), subjects.get(2), classes.get(0));
        timeTable.addEntry(1, "4", "3", (Professor) findByUsername("prof3"), subjects.get(4), classes.get(0));

        timeTable.addEntry(2, "1", "2", (Professor) findByUsername("prof2"), subjects.get(3), classes.get(1));
        timeTable.addEntry(2, "2", "1", (Professor) findByUsername("prof1"), subjects.get(1), classes.get(1));
        timeTable.addEntry(2, "3", "1", (Professor) findByUsername("prof1"), subjects.get(1), classes.get(1));
        timeTable.addEntry(2, "4", "3", (Professor) findByUsername("prof3"), subjects.get(4), classes.get(1));

        Grade grade = new Grade(5, "Kontrolni", subjects.get(0), "asdasdasd");
        ((Student) findByUsername("student11")).getGrades().add(grade);
        ((Professor) findByUsername("prof1")).getGrades().add(grade);

        grade = new Grade(4, "Kontrolni", subjects.get(0), "kyrwgfhdsg");
        ((Student) findByUsername("student11")).getGrades().add(grade);
        ((Professor) findByUsername("prof1")).getGrades().add(grade);

        grade = new Grade(4, "Kontrolni", subjects.get(0), "hiuthfsjksfdsf");
        ((Student) findByUsername("student11")).getGrades().add(grade);
        ((Professor) findByUsername("prof1")).getGrades().add(grade);
    }

    public static User findByUsername(String username) {
        for(User temp : users) {
            if(username.equals(temp.getUsername())) {
                return temp;
            }
        }
        return null;
    }

}