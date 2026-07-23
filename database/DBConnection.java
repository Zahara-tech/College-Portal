package database;

import java.io.File;
import java.net.URL;
import java.net.URLClassLoader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL =
            "jdbc:mysql://localhost:3306/eventmanagementportal?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";

    private static final String USER = "root";

    // Replace with your MySQL password
    private static final String PASSWORD = "root";

    private static Connection connection;

    private DBConnection() {
    }

    public static Connection getConnection() {

        System.out.println("RUNNING NEW DB CONNECTION");

        try {
            if (connection == null || connection.isClosed()) {
                loadDriver();
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println("HELLO ZAHARA");
            }
        } catch (SQLException e) {
            System.out.println(" Database Connection Failed.");
            e.printStackTrace();
        }

        return connection;
    }

    private static void loadDriver() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return;
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL 8 driver not found on default classpath, trying fallback loader...");
        }

        try {
            File libDir = new File("lib");
            if (libDir.exists()) {
                File[] jars = libDir.listFiles((dir, name) -> name.endsWith(".jar"));
                if (jars != null) {
                    for (File jar : jars) {
                        URL url = jar.toURI().toURL();
                        URLClassLoader classLoader = new URLClassLoader(new URL[]{url}, ClassLoader.getSystemClassLoader());
                        Thread.currentThread().setContextClassLoader(classLoader);
                        Class.forName("com.mysql.cj.jdbc.Driver", true, classLoader);
                        return;
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("MySQL driver could not be loaded.");
            e.printStackTrace();
        }
    }

    public static void closeConnection() {

        try {

            if (connection != null && !connection.isClosed()) {

                connection.close();

                System.out.println(" Connection Closed.");

            }

        } catch (SQLException e) {

            e.printStackTrace();

        }

    }

}