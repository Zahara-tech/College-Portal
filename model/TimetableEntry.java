package model;

public class TimetableEntry {

    private String time;
    private String subject;

    public TimetableEntry() {
    }

    public TimetableEntry(String time, String subject) {
        this.time = time;
        this.subject = subject;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }
}