package db;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {
        Connection con = null;

        try {
            // Step 1: Load Driver (IMPORTANT for beginners)
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Step 2: Correct URL (added timezone fix)
            String url = "jdbc:mysql://localhost:3306/habit_db?useSSL=false&serverTimezone=UTC";
            String user = "root";
            String password = "root"; 

            con = DriverManager.getConnection(url, user, password);

            System.out.println("Connected to database");

        } catch (Exception e) {
            System.out.println("Connection failed");
            e.printStackTrace();
        }

        return con;
    }
}