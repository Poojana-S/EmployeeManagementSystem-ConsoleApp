import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws SQLException{
        EmployeeDAO dao = new EmployeeDAO();
        Scanner sc = new Scanner(System.in);
        boolean running=true;
        while(running){
            System.out.println();
            System.out.println("Employee Management System");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Search Employee By ID");
            System.out.println("4. Update Employee Details");
            System.out.println("5. Delete Employee");
            System.out.println("6. Search Employees By Department");
            System.out.println("7. Display Employees Above A Salary");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");
            if(!sc.hasNextInt()){
                System.out.println("Invalid choice");
                sc.next();
                continue;
            }
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addEmployee(dao,sc);
                    break;
                
                case 2:
                    viewEmployee(dao,sc);
                    break;

                case 3:
                    viewEmployeeById(dao,sc);
                    break;
                
                case 4:
                    updateEmployee(dao,sc);
                    break;

                case 5:
                    deleteEmployee(dao,sc);
                    break;

                case 6:
                    searchByDepartment(dao,sc);
                    break;

                case 7:
                    employeeAboveSalary(dao,sc);
                    break;
                
                case 8:
                    System.out.println("Exiting the application!!");
                    running=false;
                    break;
                
                default:
                    System.out.println("Invalid Choice");
                    break;
            }
        }
        sc.close();
    }

    public static void addEmployee(EmployeeDAO dao, Scanner sc) throws SQLException {
        System.out.println();
        System.out.println("Add new employee");
        System.out.print("Enter employee id: ");
        int id=sc.nextInt();
        System.out.print("Enter employee name: ");
        sc.nextLine();
        String name=sc.nextLine();
        System.out.print("Enter employee email: ");
        String email=sc.nextLine();
        System.out.print("Enter employee phone number: ");
        String phoneNumber=sc.nextLine();
        System.out.print("Enter employee department: ");
        String department=sc.nextLine();
        System.out.print("Enter employee designation: ");
        String designation=sc.nextLine();
        System.out.print("Enter employee salary: ");
        double salary=sc.nextDouble();
        sc.nextLine();
        System.out.print("Enter joining date (yyyy-mm-dd): ");
        LocalDate joiningDate = LocalDate.parse(sc.nextLine());

        Employee e = new Employee(id, name, email, phoneNumber, department, designation, salary, joiningDate, true);

        boolean success = dao.insertEmployee(e);

        if(success){
            System.out.println("Employee added successfully");
        }

    }

    public static void viewEmployee(EmployeeDAO dao, Scanner sc) throws SQLException {
        ArrayList<Employee> employees = dao.readEmployee();
        if(employees.isEmpty()){
            System.out.println("Employees not found");
        }
        else{
            for(Employee employee : employees){
                displayEmployee(employee);
            }
        }
    }

    public static void viewEmployeeById(EmployeeDAO dao, Scanner sc) throws SQLException {
        System.out.print("Enter employee id: ");
        int id=sc.nextInt();
        Employee e = dao.readEmployeeById(id);
        if(e == null){
            System.out.println("Employee not found");
        }
        else{
            System.out.println("Employee Details:");
            displayEmployee(e);
        }
    }

    public static void updateEmployee(EmployeeDAO dao, Scanner sc) throws SQLException {
        System.out.println("Update employee details");
        System.out.print("Enter Employee id: ");
        int id = sc.nextInt();
        // Salary Alone implemented
        System.out.print("Enter salary to update: ");
        double salary = sc.nextDouble();
        boolean success = dao.updateEmployee(id, salary);
        if(success){
            System.out.println("Employee details updated successfully");
        }
        else {
            System.out.println("Employee not found");
        }
    }

    public static void deleteEmployee(EmployeeDAO dao, Scanner sc) throws SQLException {
        System.out.println("Delete employee");
        System.out.print("Enter id to delete: ");
        int id = sc.nextInt();
        boolean success = dao.deleteEmployee(id);
        if(success){
            System.out.println("Employee deleted successfully");
        }
        else {
            System.out.println("Employee not found");
        }
    }

    public static void searchByDepartment(EmployeeDAO dao, Scanner sc) throws SQLException {
        System.out.println("Search by department");
        System.out.print("Enter department: ");
        sc.nextLine();
        String department = sc.nextLine();
        department = department.toUpperCase();
        ArrayList<Employee> employees = dao.readByDepartment(department);
        if(employees.isEmpty()){
            System.out.println("No employees in " + department + " department");
        }
        else{
            for(Employee employee : employees){
                displayEmployee(employee);
            }
        }
    }

    public static void employeeAboveSalary(EmployeeDAO dao, Scanner sc) throws SQLException {
        System.out.println("Employees Whose Salary is More than given salary");
        System.out.print("Enter Min Salary: ");
        double salary = sc.nextDouble();
        ArrayList<Employee> employees = dao.readEmployeeAboveSalary(salary);
        if(employees.isEmpty()){
            System.out.println("No employee is more than " + salary + " salary");
        }
        else {
            for(Employee employee : employees){
                displayEmployee(employee);
            }
        }
    }

    public static void displayEmployee(Employee e){
        System.out.println();
        System.out.println("Employee Details");
        System.out.println("Employee id: " + e.getId());
        System.out.println("Employee name: " + e.getName());
        System.out.println("Employee email: " + e.getEmail());
        System.out.println("Employee phone number: " + e.getPhoneNumber());
        System.out.println("Employee department: " + e.getDepartment());
        System.out.println("Employee designation: " + e.getDesignation());
        System.out.println("Employee salary: " + e.getSalary());
        System.out.println("Employee Joining date: " + e.getJoiningDate());
        System.out.println("Employee is Active: " + e.getIsActive());
    }
}