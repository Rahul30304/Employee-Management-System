package myproject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;


public class EmployeeDAO {
	 // Add Employee
    public void addEmployee() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Designation: ");
        String designation = sc.nextLine();
        System.out.print("Enter Salary: ");
        double salary = sc.nextDouble();
        System.out.print("Enter Department ID: ");
        int deptId = sc.nextInt();

        try (Connection con = DBConnection.getConnection()) {
            String sql = "INSERT INTO Employee(emp_name, designation, salary, dept_id) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, designation);
            ps.setDouble(3, salary);
            ps.setInt(4, deptId);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Employee Added Successfully!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // View Employees
    public void viewEmployees() {
        try (Connection con = DBConnection.getConnection()) {
            String sql = "SELECT e.emp_id, e.emp_name, e.designation, e.salary, d.dept_name " +
                         "FROM Employee e JOIN Department d ON e.dept_id=d.dept_id";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            System.out.println("ID | Name | Designation | Salary | Department");
            while (rs.next()) {
                System.out.println(rs.getInt(1) + " | " +
                                   rs.getString(2) + " | " +
                                   rs.getString(3) + " | " +
                                   rs.getDouble(4) + " | " +
                                   rs.getString(5));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    // Update Employee details safely
    public void updateEmployee() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Employee ID to update: ");
        int empId = sc.nextInt();
        sc.nextLine(); // consume newline

        System.out.print("Enter New Name: ");
        String name = sc.nextLine();
        System.out.print("Enter New Designation: ");
        String designation = sc.nextLine();
        System.out.print("Enter New Salary: ");
        double salary = sc.nextDouble();
        System.out.print("Enter New Department ID: ");
        int deptId = sc.nextInt();

        try (Connection con = DBConnection.getConnection()) {

            // Check if department exists
            String checkDept = "SELECT * FROM Department WHERE dept_id=?";
            PreparedStatement psCheck = con.prepareStatement(checkDept);
            psCheck.setInt(1, deptId);
            ResultSet rs = psCheck.executeQuery();
            if (!rs.next()) {
                System.out.println("Department ID not found! Update aborted.");
                return;
            }

            // Update Employee
            String sql = "UPDATE Employee SET emp_name=?, designation=?, salary=?, dept_id=? WHERE emp_id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, designation);
            ps.setDouble(3, salary);
            ps.setInt(4, deptId);
            ps.setInt(5, empId);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Employee Updated Successfully!");
            } else {
                System.out.println("Employee Not Found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Delete Employee
    public void deleteEmployee(int empId) {
        try (Connection con = DBConnection.getConnection()) {
            String sql = "DELETE FROM Employee WHERE emp_id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, empId);
            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Employee Deleted Successfully!");
            } else {
                System.out.println("Employee Not Found!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
