package myproject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;



public class AdminDAO {
	// Admin Registration
    public void registerAdmin() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Username: ");
        String username = sc.next();
        System.out.print("Enter Password: ");
        String password = sc.next();

        try (Connection con = DBConnection.getConnection()) {
            String sql = "INSERT INTO Admin(username, password) VALUES (?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, password);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Admin Registered Successfully!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Admin Login
    public boolean loginAdmin() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Username: ");
        String username = sc.next();
        System.out.print("Enter Password: ");
        String password = sc.next();

        try (Connection con = DBConnection.getConnection()) {
            String sql = "SELECT * FROM Admin WHERE username=? AND password=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Login Successful!");
                return true;
            } else {
                System.out.println("Invalid Credentials!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

}
