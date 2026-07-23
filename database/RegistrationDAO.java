package database;

import java.sql.*;
import java.util.ArrayList;

public class RegistrationDAO {

    Connection con = DBConnection.getConnection();

    // Register Student

    public boolean registerStudent(String rollNo,int eventId){

        String sql="INSERT INTO registrations(roll_no,event_id) VALUES(?,?)";

        try{

            PreparedStatement ps=con.prepareStatement(sql);

            ps.setString(1,rollNo);

            ps.setInt(2,eventId);

            return ps.executeUpdate()>0;

        }

        catch(SQLException e){

            e.printStackTrace();

        }

        return false;

    }

    // Check Registration

    public boolean alreadyRegistered(String rollNo,int eventId){

        String sql="SELECT * FROM registrations WHERE roll_no=? AND event_id=?";

        try{

            PreparedStatement ps=con.prepareStatement(sql);

            ps.setString(1,rollNo);

            ps.setInt(2,eventId);

            ResultSet rs=ps.executeQuery();

            return rs.next();

        }

        catch(SQLException e){

            e.printStackTrace();

        }

        return false;

    }

    // Student Registered Events

    public ArrayList<Integer> getRegisteredEvents(String rollNo){

        ArrayList<Integer> list=new ArrayList<>();

        String sql="SELECT event_id FROM registrations WHERE roll_no=?";

        try{

            PreparedStatement ps=con.prepareStatement(sql);

            ps.setString(1,rollNo);

            ResultSet rs=ps.executeQuery();

            while(rs.next()){

                list.add(rs.getInt("event_id"));

            }

        }

        catch(SQLException e){

            e.printStackTrace();

        }

        return list;

    }

    public ArrayList<String[]> getParticipantsForEvent(int eventId) {

        ArrayList<String[]> list = new ArrayList<>();

        String sql = "SELECT s.roll_no, s.name, s.branch, s.year " +
                "FROM registrations r " +
                "JOIN students s ON r.roll_no = s.roll_no " +
                "WHERE r.event_id = ? " +
                "ORDER BY s.name";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, eventId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new String[]{
                        rs.getString("roll_no"),
                        rs.getString("name"),
                        rs.getString("branch"),
                        rs.getString("year")
                });
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    public int getRegistrationCount(int eventId) {
        String sql = "SELECT COUNT(*) AS count FROM registrations WHERE event_id=?";

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, eventId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt("count");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return 0;
    }

}