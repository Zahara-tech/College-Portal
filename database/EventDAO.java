package database;

import model.Event;

import java.sql.*;
import java.util.ArrayList;

public class EventDAO {

    Connection con = DBConnection.getConnection();

    // Get All Events
    public ArrayList<Event> getAllEvents() {

        ArrayList<Event> events = new ArrayList<>();

        String sql = "SELECT * FROM events ORDER BY event_date";

        try {

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {

                Event e = new Event(
                        rs.getInt("event_id"),
                        rs.getString("event_name"),
                        rs.getString("event_date"),
                        rs.getString("event_time"),
                        rs.getString("venue"),
                        rs.getString("description")
                );

                events.add(e);

            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        return events;

    }

    // Add Event
    public boolean addEvent(Event event) {

        String sql = "INSERT INTO events(event_name,event_date,event_time,venue,description) VALUES(?,?,?,?,?)";

        try {

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, event.eventName);
            ps.setString(2, event.date);
            ps.setString(3, event.time);
            ps.setString(4, event.venue);
            ps.setString(5, event.description);

            return ps.executeUpdate() > 0;

        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        return false;

    }

    // Delete Event

    public boolean deleteEvent(int id) {

        String deleteRegistrationsSql = "DELETE FROM registrations WHERE event_id=?";
        String deleteEventSql = "DELETE FROM events WHERE event_id=?";

        try {
            con.setAutoCommit(false);

            try (PreparedStatement registrationPs = con.prepareStatement(deleteRegistrationsSql)) {
                registrationPs.setInt(1, id);
                registrationPs.executeUpdate();
            }

            try (PreparedStatement eventPs = con.prepareStatement(deleteEventSql)) {
                eventPs.setInt(1, id);
                boolean deleted = eventPs.executeUpdate() > 0;
                con.commit();
                con.setAutoCommit(true);
                return deleted;
            }

        } catch (SQLException ex) {
            try {
                con.rollback();
                con.setAutoCommit(true);
            } catch (SQLException rollbackEx) {
                rollbackEx.printStackTrace();
            }
            ex.printStackTrace();
        }

        return false;

    }

    // Dynamic participant count for an event
    public int getRegistrationCount(int eventId) {
        String sql = "SELECT COUNT(*) AS registration_count FROM registrations WHERE event_id=?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, eventId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt("registration_count");
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        return 0;
    }

    // Search Event

    public Event getEventById(int id) {

        String sql = "SELECT * FROM events WHERE event_id=?";

        try {

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if(rs.next()){

                return new Event(

                        rs.getInt("event_id"),
                        rs.getString("event_name"),
                        rs.getString("event_date"),
                        rs.getString("event_time"),
                        rs.getString("venue"),
                        rs.getString("description")

                );

            }

        }

        catch(SQLException ex){

            ex.printStackTrace();

        }

        return null;

    }

}