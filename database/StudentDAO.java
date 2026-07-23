package database;

import model.Student;

import java.sql.*;
import java.util.ArrayList;

public class StudentDAO {

    Connection con = DBConnection.getConnection();

    public Student getStudentByRoll(String rollNo) {

        Student student = null;

        String sql = "SELECT * FROM students WHERE roll_no=?";

        try {

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, rollNo);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                student = new Student(

                        rs.getString("roll_no"),
                        rs.getString("name"),
                        rs.getString("branch"),
                        rs.getString("year"),

                        rs.getDouble("attendance_dsa"),
                        rs.getDouble("attendance_dms"),
                        rs.getDouble("attendance_dsco"),
                        rs.getDouble("attendance_dbms"),

                        rs.getDouble("sgpa1"),
                        rs.getDouble("sgpa2"),
                        rs.getDouble("cgpa")

                );

            }

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return student;

    }

    public ArrayList<Student> getAllStudents() {

        ArrayList<Student> list = new ArrayList<>();

        String sql = "SELECT * FROM students";

        try {

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {

                Student s = new Student(

                        rs.getString("roll_no"),
                        rs.getString("name"),
                        rs.getString("branch"),
                        rs.getString("year"),

                        rs.getDouble("attendance_dsa"),
                        rs.getDouble("attendance_dms"),
                        rs.getDouble("attendance_dsco"),
                        rs.getDouble("attendance_dbms"),

                        rs.getDouble("sgpa1"),
                        rs.getDouble("sgpa2"),
                        rs.getDouble("cgpa")
                );

                list.add(s);

            }

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return list;

    }

}