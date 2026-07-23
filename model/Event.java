package model;

public class Event {

    public int eventID;
    public String eventName;
    public String date;
    public String time;
    public String venue;
    public String description;

    public Event() {
    }

    public Event(int eventID, String eventName, String date,
                 String time, String venue, String description) {

        this.eventID = eventID;
        this.eventName = eventName;
        this.date = date;
        this.time = time;
        this.venue = venue;
        this.description = description;
    }

    public int getEventID() {
        return eventID;
    }

    public void setEventID(int eventID) {
        this.eventID = eventID;
    }

    public String getEventName() {
        return eventName;
    }

    public void setEventName(String eventName) {
        this.eventName = eventName;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getVenue() {
        return venue;
    }

    public void setVenue(String venue) {
        this.venue = venue;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}