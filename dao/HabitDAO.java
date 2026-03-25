package dao;

import db.DBConnection;
import model.Habit;

import java.sql.*;

public class HabitDAO {

    
    public void addHabit(Habit h) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO habits(name, status, date) VALUES(?,?,?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, h.getName());
            ps.setString(2, h.getStatus());
            ps.setString(3, h.getDate());

            ps.executeUpdate();

            System.out.println("Habit added successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    
    public void viewHabits() {
        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM habits";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                        rs.getString("name") + " | " +
                        rs.getString("status") + " | " +
                        rs.getString("date")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    
    public void updateStatus(int id, String status) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "UPDATE habits SET status=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, status);
            ps.setInt(2, id);

            ps.executeUpdate();

            System.out.println("Updated successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    
    public void deleteHabit(int id) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "DELETE FROM habits WHERE id=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);
            ps.executeUpdate();

            System.out.println("Deleted successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}