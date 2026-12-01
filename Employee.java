import java.time.LocalDate;

public class Employee{
    private int id;
    private String name;
    private String email;
    private String phoneNumber;
    private String department;
    private String designation;
    private double salary;
    private LocalDate joiningDate;
    private boolean isActive;

    public Employee(int id, String name, String email, String phoneNumber, String department, String designation, double salary, LocalDate joiningDate, boolean isActive){
        this.id=id;
        this.name=name;
        this.email=email;
        this.phoneNumber=phoneNumber;
        this.department=department;
        this.designation=designation;
        this.salary=salary;
        this.joiningDate=joiningDate;
        this.isActive=isActive;
    }

    public int getId(){
        return this.id;
    }

    public String getName(){
        return this.name;
    }

    public String getEmail(){
        return this.email;
    }

    public String getPhoneNumber(){
        return this.phoneNumber;
    }

    public String getDepartment(){
        return this.department;
    }

    public String getDesignation(){
        return this.designation;
    }

    public double getSalary(){
        return this.salary;
    }

    public LocalDate getJoiningDate(){
        return this.joiningDate;
    }

    public boolean getIsActive(){
        return this.isActive;
    }

}