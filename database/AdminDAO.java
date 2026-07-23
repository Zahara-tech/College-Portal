package database;

import java.sql.*;

public class AdminDAO {

    Connection con=DBConnection.getConnection();

    public boolean login(String username,String password){

        String sql="SELECT * FROM admin WHERE username=? AND password=?";

        try{

            PreparedStatement ps=con.prepareStatement(sql);

            ps.setString(1,username);

            ps.setString(2,password);

            ResultSet rs=ps.executeQuery();

            return rs.next();

        }

        catch(SQLException e){

            e.printStackTrace();

        }

        return false;

    }

}