package ems;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== Employee Management System =====");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Delete Employee");
            System.out.println("4. Update Employee Salary");
            System.out.println("5. Search Employee");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Department: ");
                    String dept = sc.nextLine();

                    System.out.print("Enter Salary: ");
                    double salary = sc.nextDouble();
                    sc.nextLine();

                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();

                    EmployeeDAO.addEmployee(name, dept, salary, email);
                    break;

                case 2:

                    EmployeeDAO.viewEmployees();
                    break;

                case 3:

                    System.out.print("Enter Employee ID to Delete: ");
                    int id = sc.nextInt();

                    EmployeeDAO.deleteEmployee(id);
                    break;

                case 4:

                    System.out.print("Enter Employee ID: ");
                    int uid = sc.nextInt();

                    System.out.print("Enter New Salary: ");
                    double sal = sc.nextDouble();

                    EmployeeDAO.updateEmployee(uid, sal);
                    break;

                case 5:

                    System.out.print("Enter Employee ID to Search: ");
                    int sid = sc.nextInt();

                    EmployeeDAO.searchEmployee(sid);
                    break;

                case 6:

                    System.out.println("Program Closed");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");

            }

        }

    }
}