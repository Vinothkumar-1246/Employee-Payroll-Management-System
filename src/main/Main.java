package main;

import java.util.Scanner;

import dao.EmployeeDAO;
import model.Employee;
import service.PayrollService;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        EmployeeDAO dao = new EmployeeDAO();

        while (true) {

            System.out.println("\n=================================");
            System.out.println(" EMPLOYEE PAYROLL MANAGEMENT");
            System.out.println("=================================");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Salary");
            System.out.println("5. Delete Employee");
            System.out.println("6. Exit");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Employee Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Department: ");
                    String dept = sc.nextLine();

                    System.out.print("Enter Salary: ");
                    double salary = sc.nextDouble();

                    double bonus =
                            PayrollService.calculateBonus(salary);

                    double tax =
                            PayrollService.calculateTax(salary);

                    double totalSalary =
                            PayrollService.calculateTotalSalary(
                                    salary,
                                    bonus,
                                    tax);

                    Employee emp =
                            new Employee(
                                    id,
                                    name,
                                    dept,
                                    salary,
                                    bonus,
                                    tax,
                                    totalSalary);

                    dao.addEmployee(emp);

                    break;

                case 2:

                    dao.viewEmployees();

                    break;

                case 3:

                    System.out.print(
                            "Enter Employee ID to Search: ");

                    int searchId = sc.nextInt();

                    dao.searchEmployee(searchId);

                    break;

                case 4:

                    System.out.print(
                            "Enter Employee ID: ");

                    int updateId = sc.nextInt();

                    System.out.print(
                            "Enter New Salary: ");

                    double newSalary = sc.nextDouble();

                    double newBonus =
                            PayrollService.calculateBonus(
                                    newSalary);

                    double newTax =
                            PayrollService.calculateTax(
                                    newSalary);

                    double newTotal =
                            PayrollService.calculateTotalSalary(
                                    newSalary,
                                    newBonus,
                                    newTax);

                    dao.updateSalary(
                            updateId,
                            newSalary,
                            newBonus,
                            newTax,
                            newTotal);

                    break;

                case 5:

                    System.out.print(
                            "Enter Employee ID to Delete: ");

                    int deleteId = sc.nextInt();

                    dao.deleteEmployee(deleteId);

                    break;

                case 6:

                    System.out.println(
                            "\nThank You!");

                    sc.close();

                    System.exit(0);

                    break;

                default:

                    System.out.println(
                            "\nInvalid Choice!");
            }
        }
    }
}