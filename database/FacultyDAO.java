package database;

import model.Faculty;

import java.sql.*;
import java.util.ArrayList;

public class FacultyDAO {

    private Connection con = DBConnection.getConnection();

    public ArrayList<Faculty> getAllFaculty() {

        ArrayList<Faculty> list = new ArrayList<>();

        String sql = "SELECT * FROM faculty";

        try {

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {

                Faculty faculty = new Faculty(

                        rs.getString("faculty_name"),
                        rs.getString("subject")

                );

                list.add(faculty);

            }

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return list;
    }
}