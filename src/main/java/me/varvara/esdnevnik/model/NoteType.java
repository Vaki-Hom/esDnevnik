package me.varvara.esdnevnik.model;

public enum NoteType {

    PRIVATE("Privatna"),
    PUBLIC("Javna");

    private String type;

    NoteType(String type) {
        this.type = type;
    }

    @Override
    public String toString() {
        return type;
    }
}
