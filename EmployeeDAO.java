import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;


public class EmployeeDAO {
    public boolean insertEmployee(Employee employee) throws SQLException{

        String sql = "INSERT INTO Employees VALUES (?,?,?,?,?,?,?,?,?)";

        try (
            Connection connection = DBConnection.getConnection();
            PreparedStatement ps = connection.prepareStatement(sql);
        ) {
            ps.setInt(1,employee.getId());
            ps.setString(2, employee.getName());
            ps.setString(3, employee.getEmail());
            ps.setString(4, employee.getPhoneNumber());
            ps.setString(5, employee.getDepartment());
            ps.setString(6, employee.getDesignation());
            ps.setDouble(7, employee.getSalary());
            ps.setDate(8, Date.valueOf(employee.getJoiningDate()));
            ps.setBoolean(9, employee.getIsActive());

            int rows = ps.executeUpdate();

            return rows > 0;

        }
        catch (SQLException e){
            e.printStackTrace();
        }
        return false;
    }

    public ArrayList<Employee> readEmployee() throws SQLException {
        ArrayList<Employee> employees = new ArrayList<>();
        String sql = "SELECT * FROM Employees";
        try (
            Connection connection = DBConnection.getConnection();
            PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
        ) {
            while(rs.next()){
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String email = rs.getString("email");
                String phoneNumber = rs.getString("phoneNumber");
                String department = rs.getString("department");
                String designation = rs.getString("designation");
                double salary = rs.getDouble("salary");
                LocalDate joiningDate = rs.getDate("joiningDate").toLocalDate();
                boolean isActive = rs.getBoolean("isActive");

                Employee e = new Employee(id, name, email, phoneNumber, department, designation, salary, joiningDate, isActive);
                
                employees.add(e);

            }
        }
        return employees;
    }

    public Employee readEmployeeById(int eid) throws SQLException {
        String sql = "SELECT * FROM Employees WHERE id = ?";
        
        try (
            Connection connection = DBConnection.getConnection();
            PreparedStatement ps = connection.prepareStatement(sql);
        ) {
            ps.setInt(1,eid);
            try(ResultSet rs = ps.executeQuery()){
                if(rs.next()){
                    int id = rs.getInt("id");
                    String name = rs.getString("name");
                    String email = rs.getString("email");
                    String phoneNumber = rs.getString("phoneNumber");
                    String department = rs.getString("department");
                    String designation = rs.getString("designation");
                    double salary = rs.getDouble("salary");
                    LocalDate joiningDate = rs.getDate("joiningDate").toLocalDate();
                    boolean isActive = rs.getBoolean("isActive");

                    return new Employee(id, name, email, phoneNumber, department, designation, salary, joiningDate, isActive);
                }
            }
        }
        catch (SQLException e){
            e.printStackTrace();
        }
        return null;
    }

    public boolean updateEmployee(int id, double salary) throws SQLException {
        String sql = "UPDATE Employees SET salary = ? WHERE id = ?";
        try (
            Connection connection = DBConnection.getConnection();
            PreparedStatement ps = connection.prepareStatement(sql);
        ) {
            ps.setInt(2, id);
            ps.setDouble(1, salary);

            int rows = ps.executeUpdate();

            return rows > 0;

        }
        catch (SQLException e){
            e.printStackTrace();
        }
        return false;
    }

    public boolean deleteEmployee(int id) throws SQLException {
        String sql = "DELETE FROM Employees WHERE id = ?";

        try (
            Connection connection = DBConnection.getConnection();
            PreparedStatement ps = connection.prepareStatement(sql);
        ) {
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            return rows > 0;
        }
        catch (SQLException e){
            e.printStackTrace();
        }
        return false;
    }

    public ArrayList<Employee> readByDepartment(String edepartment) throws SQLException {
        ArrayList<Employee> employees = new ArrayList<>();
        String sql = "SELECT * FROM Employees WHERE department = ?";
        try (
            Connection connection = DBConnection.getConnection();
            PreparedStatement ps = connection.prepareStatement(sql);
        ) {
            ps.setString(1, edepartment);
            try (ResultSet rs = ps.executeQuery()){
                while(rs.next()){
                    int id = rs.getInt("id");
                    String name = rs.getString("name");
                    String email = rs.getString("email");
                    String phoneNumber = rs.getString("phoneNumber");
                    String department = rs.getString("department");
                    String designation = rs.getString("designation");
                    double salary = rs.getDouble("salary");
                    LocalDate joiningDate = rs.getDate("joiningDate").toLocalDate();
                    boolean isActive = rs.getBoolean("isActive");  
                    Employee employee = new Employee(id, name, email, phoneNumber, department, designation, salary, joiningDate, isActive);
                    employees.add(employee);    
                }          
            }
        }
        return employees;
    }

    public ArrayList<Employee> readEmployeeAboveSalary(double esalary) throws SQLException {
        ArrayList<Employee> employees = new ArrayList<>();
        String sql = "SELECT * FROM Employees WHERE salary > ?";
        try (
            Connection connection = DBConnection.getConnection();
            PreparedStatement ps = connection.prepareStatement(sql);
        ) {
            ps.setDouble(1, esalary);
            try (ResultSet rs = ps.executeQuery()){
                while(rs.next()){
                    int id = rs.getInt("id");
                    String name = rs.getString("name");
                    String email = rs.getString("email");
                    String phoneNumber = rs.getString("phoneNumber");
                    String department = rs.getString("department");
                    String designation = rs.getString("designation");
                    double salary = rs.getDouble("salary");
                    LocalDate joiningDate = rs.getDate("joiningDate").toLocalDate();
                    boolean isActive = rs.getBoolean("isActive");  
                    Employee employee = new Employee(id, name, email, phoneNumber, department, designation, salary, joiningDate, isActive);
                    employees.add(employee);       
                }       
            }
        }        
        return employees;
    }

}