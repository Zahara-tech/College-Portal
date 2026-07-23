package database;

import model.Course;

import java.sql.*;
import java.util.ArrayList;

public class CourseDAO {

    private Connection con = DBConnection.getConnection();

    public ArrayList<Course> getAllCourses() {

        ArrayList<Course> list = new ArrayList<>();

        String sql = "SELECT * FROM courses";

        try {

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {

                Course course = new Course(

                        rs.getString("course_name"),
                        rs.getString("course_code"),
                        rs.getString("course_type"),
                        rs.getInt("credits"),
                        rs.getString("faculty_name")

                );

                list.add(course);

            }

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return list;
    }
}