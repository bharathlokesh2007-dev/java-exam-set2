import java.sql.*;
import java.util.*;

class DBConnection {
    static Connection getConnection() {
        Connection con = null;

        try {
            String url = "jdbc:mysql://localhost:3306/company_db";
            String username = "root";
            String password = "your_password";

            con = DriverManager.getConnection(url, username, password);
            System.out.println("Database Connected Successfully");

        } catch (SQLException e) {
            System.out.println(e);
        }

        return con;
    }
}

class EmployeeDAO {
    Connection con = DBConnection.getConnection();
    Scanner sc = new Scanner(System.in);

    void insertEmployee() {
        try {
            System.out.print("Enter Employee ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Employee Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Designation: ");
            String designation = sc.nextLine();

            System.out.print("Enter Department: ");
            String department = sc.nextLine();

            System.out.print("Enter Salary: ");
            double salary = sc.nextDouble();

            String query = "INSERT INTO employees VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, designation);
            ps.setString(4, department);
            ps.setDouble(5, salary);

            ps.executeUpdate();

            System.out.println("Employee Inserted Successfully");

        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    void displayEmployees() {
        try {
            String query = "SELECT * FROM employees";

            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println("Employee ID: " + rs.getInt("employee_id"));
                System.out.println("Employee Name: " + rs.getString("employee_name"));
                System.out.println("Designation: " + rs.getString("designation"));
                System.out.println("Department: " + rs.getString("department"));
                System.out.println("Salary: " + rs.getDouble("salary"));
                System.out.println("----------------------");
            }

        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    void updateEmployee() {
        try {
            System.out.print("Enter Employee ID: ");
            int id = sc.nextInt();

            System.out.print("Enter New Salary: ");
            double salary = sc.nextDouble();

            String query = "UPDATE employees SET salary = ? WHERE employee_id = ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setDouble(1, salary);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Employee Updated Successfully");
            else
                System.out.println("Employee Not Found");

        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    void deleteEmployee() {
        try {
            System.out.print("Enter Employee ID: ");
            int id = sc.nextInt();

            String query = "DELETE FROM employees WHERE employee_id = ?";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Employee Deleted Successfully");
            else
                System.out.println("Employee Not Found");

        } catch (SQLException e) {
            System.out.println(e);
        }
    }
}

public class EmployeeManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EmployeeDAO dao = new EmployeeDAO();

        int choice;

        do {
            System.out.println("\n1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    dao.insertEmployee();
                    break;

                case 2:
                    dao.displayEmployees();
                    break;

                case 3:
                    dao.updateEmployee();
                    break;

                case 4:
                    dao.deleteEmployee();
                    break;

                case 5:
                    System.out.println("Exited!");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 5);

        sc.close();
    }
}