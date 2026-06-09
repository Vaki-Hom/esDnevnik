package me.varvara.esdnevnik.model;

import java.util.ArrayList;
import java.util.Date;

public class Notes {

    private ArrayList<NoteEntry> entries;

    public Notes() {
        this.entries = new ArrayList<>();
    }

    public Notes(ArrayList<NoteEntry> entries) {
        this.entries = entries;
    }

    public ArrayList<NoteEntry> getEntries() {
        return entries;
    }

    public void setEntries(ArrayList<NoteEntry> entries) {
        this.entries = entries;
    }

    public void addEntry(String message, User user, NoteType type) {
        NoteEntry entry = new NoteEntry(message, new Date(), user, type);
        entries.add(entry);
    }

}
