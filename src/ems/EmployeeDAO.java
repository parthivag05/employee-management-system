package ems;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class EmployeeDAO {

    public static void addEmployee(String name, String department, double salary, String email) {

        try {

            Connection conn = DBConnection.getConnection();

            String sql = "INSERT INTO employees(name, department, salary, email) VALUES (?, ?, ?, ?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, name);
            ps.setString(2, department);
            ps.setDouble(3, salary);
            ps.setString(4, email);

            ps.executeUpdate();

            System.out.println("Employee Added Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // VIEW EMPLOYEES METHOD
    public static void viewEmployees() {

        try {

            Connection conn = DBConnection.getConnection();

            String sql = "SELECT * FROM employees";

            PreparedStatement ps = conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("ID  Name  Department  Salary  Email");

            while (rs.next()) {

                System.out.println(
                        rs.getInt("id") + "  " +
                        rs.getString("name") + "  " +
                        rs.getString("department") + "  " +
                        rs.getDouble("salary") + "  " +
                        rs.getString("email"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void deleteEmployee(int id) {

        try {

            Connection conn = DBConnection.getConnection();

            String sql = "DELETE FROM employees WHERE id=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, id);

            ps.executeUpdate();

            System.out.println("Employee Deleted Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void updateEmployee(int id, double salary) {

        try {

            Connection conn = DBConnection.getConnection();

            String sql = "UPDATE employees SET salary=? WHERE id=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setDouble(1, salary);
            ps.setInt(2, id);

            ps.executeUpdate();

            System.out.println("Employee Updated Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void searchEmployee(int id) {

        try {

            Connection conn = DBConnection.getConnection();

            String sql = "SELECT * FROM employees WHERE id=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println(
                        rs.getInt("id") + " "
                        + rs.getString("name") + " "
                        + rs.getString("department") + " "
                        + rs.getDouble("salary") + " "
                        + rs.getString("email"));
            } else {
                System.out.println("Employee Not Found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}