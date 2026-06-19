package Libraries.connection;
import java.sql.*;
import java.util.Scanner;
public class Employee {
    static Scanner sc = new Scanner(System.in);
    static String url = "jdbc:mysql://localhost:3306/Mits1";
    static String user = "root";
    static String password = "root";
    public static void main(String[] args) {
        try (Connection c = DriverManager.getConnection(url, user, password)) {
            Statement stmt = c.createStatement();
            stmt.executeUpdate(
                "CREATE TABLE IF NOT EXISTS Employee(" +
                "emp_id INT PRIMARY KEY," +
                "emp_name VARCHAR(20)," +
                "job_role VARCHAR(20)," +
                "hire_date DATE," +
                "salary INT)"
            );
            System.out.println("Database Connected Successfully");
            while (true) {
                System.out.println("\n===== EMPLOYEE MANAGEMENT SYSTEM =====");
                System.out.println("1. Add Employee");
                System.out.println("2. Delete Employee");
                System.out.println("3. Update Salary");
                System.out.println("4. Display Employees");
                System.out.println("5. Display Column Details");
                System.out.println("6. Exit");
                System.out.print("Enter Choice: ");
                int choice = sc.nextInt();
                switch (choice) {
                    case 1:
                        addEmployee();
                        break;
                    case 2:
                        deleteEmployee();
                        break;
                    case 3:
                        updateSalary();
                        break;
                    case 4:
                        displayEmployees();
                        break;
                    case 5:
                        displayColumnDetails();
                        break;
                    case 6:
                        System.out.println("Exiting...");
                        System.exit(0);
                    default:
                        System.out.println("Invalid Choice");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    static void addEmployee() {
        try (Connection c = DriverManager.getConnection(url, user, password)) {
            PreparedStatement ps =c.prepareStatement("INSERT INTO Employee VALUES(?,?,?,?,?)");
            System.out.print("Enter Employee Id: ");
            int id = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter Employee Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Job Role: ");
            String role = sc.nextLine();
            System.out.print("Enter Hire Date (yyyy-mm-dd): ");
            String date = sc.nextLine();
            System.out.print("Enter Salary: ");
            int salary = sc.nextInt();
            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, role);
            ps.setDate(4, Date.valueOf(date));
            ps.setInt(5, salary);
            int rows = ps.executeUpdate();
            if (rows > 0)
                System.out.println("Employee Added Successfully");
        } catch (Exception e) {
            System.out.println(e);
        }
    }
    static void deleteEmployee() {
        try (Connection c = DriverManager.getConnection(url, user, password)) {
            System.out.print("Enter Employee Id to Delete: ");
            int id = sc.nextInt();
            PreparedStatement ps = c.prepareStatement("DELETE FROM Employee WHERE emp_id=?");
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            if (rows > 0)
                System.out.println("Employee Deleted Successfully");
            else
                System.out.println("Employee Not Found");
        } catch (Exception e) {
            System.out.println(e);
        }
    }
    static void updateSalary() {
        try (Connection c = DriverManager.getConnection(url, user, password)) {
            System.out.print("Enter Employee Id: ");
            int id = sc.nextInt();
            System.out.print("Enter New Salary: ");
            int salary = sc.nextInt();
            PreparedStatement ps =c.prepareStatement("UPDATE Employee SET salary=? WHERE emp_id=?");
            ps.setInt(1, salary);
            ps.setInt(2, id);
            int rows = ps.executeUpdate();
            if (rows > 0)
                System.out.println("Salary Updated Successfully");
            else
                System.out.println("Employee Not Found");
        } catch (Exception e) {
            System.out.println(e);
        }
    }
    static void displayEmployees() {
        try (Connection c = DriverManager.getConnection(url, user, password);
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM Employee")) {
            System.out.println("\nID\tNAME\tROLE\tDATE\tSALARY");
            System.out.println("--------------------------------------------");
            while (rs.next()) {
                System.out.println(
                        rs.getInt("emp_id") + "\t" +
                        rs.getString("emp_name") + "\t" +
                        rs.getString("job_role") + "\t" +
                        rs.getDate("hire_date") + "\t" +
                        rs.getInt("salary"));
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }
    static void displayColumnDetails() {
    try (Connection c = DriverManager.getConnection(url, user, password)) {

        sc.nextLine(); 
        System.out.print("Enter Column Name (emp_id, emp_name, job_role, hire_date, salary): ");
        String column = sc.nextLine();

        String query = "SELECT " + column + " FROM Employee";

        Statement st = c.createStatement();
        ResultSet rs = st.executeQuery(query);

        System.out.println("\n" + column);
        System.out.println("---------------");

        while (rs.next()) {
            System.out.println(rs.getString(1));
        }

    } catch (SQLException e) {
        System.out.println("Invalid Column Name");
    } catch (Exception e) {
        System.out.println(e);
    }
}
}