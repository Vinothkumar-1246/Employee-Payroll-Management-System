package dao;

import db.DBConnection;
import model.Employee;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class EmployeeDAO {

    // Add Employee
    public void addEmployee(Employee e) {

        String sql =
                "INSERT INTO employee VALUES(?,?,?,?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps =
                     con.prepareStatement(sql)) {

            ps.setInt(1, e.getId());
            ps.setString(2, e.getName());
            ps.setString(3, e.getDepartment());
            ps.setDouble(4, e.getSalary());
            ps.setDouble(5, e.getBonus());
            ps.setDouble(6, e.getTax());
            ps.setDouble(7, e.getTotalSalary());

            ps.executeUpdate();

            System.out.println(
                    "\nEmployee Added Successfully");

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    // View All Employees
    public void viewEmployees() {

        String sql = "SELECT * FROM employee";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps =
                     con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println(
                    "\nID\tNAME\tDEPT\tSALARY\tBONUS\tTAX\tTOTAL");

            while (rs.next()) {

                System.out.println(
                        rs.getInt("id") + "\t" +
                        rs.getString("name") + "\t" +
                        rs.getString("department") + "\t" +
                        rs.getDouble("salary") + "\t" +
                        rs.getDouble("bonus") + "\t" +
                        rs.getDouble("tax") + "\t" +
                        rs.getDouble("total_salary"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Search Employee
    public void searchEmployee(int id) {

        String sql =
                "SELECT * FROM employee WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps =
                     con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("\nEmployee Found");

                System.out.println(
                        "ID : " + rs.getInt("id"));
                System.out.println(
                        "Name : " + rs.getString("name"));
                System.out.println(
                        "Department : " +
                                rs.getString("department"));
                System.out.println(
                        "Total Salary : " +
                                rs.getDouble("total_salary"));

            } else {

                System.out.println(
                        "\nEmployee Not Found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Delete Employee
    public void deleteEmployee(int id) {

        String sql =
                "DELETE FROM employee WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps =
                     con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println(
                        "\nEmployee Deleted Successfully");
            } else {
                System.out.println(
                        "\nEmployee Not Found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Update Salary
    public void updateSalary(int id,
                             double salary,
                             double bonus,
                             double tax,
                             double totalSalary) {

        String sql =
                "UPDATE employee SET salary=?, bonus=?, tax=?, total_salary=? WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps =
                     con.prepareStatement(sql)) {

            ps.setDouble(1, salary);
            ps.setDouble(2, bonus);
            ps.setDouble(3, tax);
            ps.setDouble(4, totalSalary);
            ps.setInt(5, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println(
                        "\nSalary Updated Successfully");
            } else {
                System.out.println(
                        "\nEmployee Not Found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}