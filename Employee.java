import java.sql.*;
import java.util.Scanner;

public class EmployeeApp {
    private static final String URL = "jdbc:mysql://localhost:3306/company_db";
    private static final String USER = "root"; // your MySQL username
    private static final String PASSWORD = "root"; // your MySQL password

    private Connection conn;

    public EmployeeApp() throws SQLException {
        conn = DriverManager.getConnection(URL, USER, PASSWORD);
        System.out.println("Connected to MySQL successfully!");
    }

    // CREATE
    public void addEmployee(String name, String position, double salary) throws SQLException {
        String sql = "INSERT INTO employees (name, position, salary) VALUES (?, ?, ?)";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setString(1, name);
        stmt.setString(2, position);
        stmt.setDouble(3, salary);
        stmt.executeUpdate();
        System.out.println("Employee added successfully!");
    }

    // READ
    public void viewEmployees() throws SQLException {
        String sql = "SELECT * FROM employees";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);
        while (rs.next()) {
            System.out.printf("%d | %s | %s | %.2f%n",
                    rs.getInt("id"), rs.getString("name"),
                    rs.getString("position"), rs.getDouble("salary"));
        }
    }

    // UPDATE
    public void updateEmployee(int id, String position, double salary) throws SQLException {
        String sql = "UPDATE employees SET position = ?, salary = ? WHERE id = ?";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setString(1, position);
        stmt.setDouble(2, salary);
        stmt.setInt(3, id);
        int rows = stmt.executeUpdate();
        if (rows > 0) {
            System.out.println("Employee updated successfully!");
        } else {
            System.out.println("Employee not found.");
        }
    }

    // DELETE
    public void deleteEmployee(int id) throws SQLException {
        String sql = "DELETE FROM employees WHERE id = ?";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setInt(1, id);
        int rows = stmt.executeUpdate();
        if (rows > 0) {
            System.out.println("Employee deleted successfully!");
        } else {
            System.out.println("Employee not found.");
        }
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            EmployeeApp app = new EmployeeApp();
            while (true) {
                System.out.println("\n=== Employee Management ===");
                System.out.println("1. Add Employee");
                System.out.println("2. View Employees");
                System.out.println("3. Update Employee");
                System.out.println("4. Delete Employee");
                System.out.println("5. Exit");
                System.out.print("Enter choice: ");
                int choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        System.out.print("Enter Name: ");
                        String name = sc.next();
                        System.out.print("Enter Position: ");
                        String position = sc.next();
                        System.out.print("Enter Salary: ");
                        double salary = sc.nextDouble();
                        app.addEmployee(name, position, salary);
                        break;

                    case 2:
                        app.viewEmployees();
                        break;

                    case 3:
                        System.out.print("Enter Employee ID to Update: ");
                        int idU = sc.nextInt();
                        System.out.print("Enter New Position: ");
                        String posU = sc.next();
                        System.out.print("Enter New Salary: ");
                        double salU = sc.nextDouble();
                        app.updateEmployee(idU, posU, salU);
                        break;

                    case 4:
                        System.out.print("Enter Employee ID to Delete: ");
                        int idD = sc.nextInt();
                        app.deleteEmployee(idD);
                        break;

                    case 5:
                        System.out.println("Exiting...");
                        System.exit(0);

                    default:
                        System.out.println("Invalid choice. Try again.");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}