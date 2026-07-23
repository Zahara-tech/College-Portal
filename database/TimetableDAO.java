package database;

import model.TimetableEntry;

import java.sql.*;
import java.util.ArrayList;

public class TimetableDAO {

    private Connection con = DBConnection.getConnection();

    public ArrayList<TimetableEntry> getTimetable() {

        ArrayList<TimetableEntry> list = new ArrayList<>();

        String sql = "SELECT * FROM timetable";

        try {

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {

                TimetableEntry entry = new TimetableEntry(

                        rs.getString("time_slot"),
                        rs.getString("subject")

                );

                list.add(entry);

            }

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return list;
    }
}