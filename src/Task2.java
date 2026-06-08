
class Employee{
    private int employeeId;
    private String employeeName;
    private String designation;
    private int salary;

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        if(salary>=0) {
            this.salary = salary;
        }
        else {
            System.out.println("Salary can't be negative");
        }
    }
    public void displayEmployeeDetails(){
        System.out.println("Employee{" +
                "employeeId=" + employeeId +
                ", employeeName='" + employeeName + '\'' +
                ", designation='" + designation + '\'' +
                ", salary=" + salary +
                '}');
    }

    public Employee(int employeeId, String employeeName, String designation, int salary) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.designation = designation;
        if(salary>=0) {
            this.salary = salary;
        }
        else{
            salary=0;
            System.out.println("Salary can't be negative, setting default value to 0");
        }
    }
}

public class Task2 {
    public static void main(String[] args) {
        Employee employee1 = new Employee(
                101,
                "Rahul Sharma",
                "Java Developer",
                65000
        );

        Employee employee2 = new Employee(
                102,
                "Priya Verma",
                "Software Engineer",
                72000
        );

        Employee employee3 = new Employee(
                103,
                "Aman Singh",
                "Backend Developer",
                68000
        );

        employee1.displayEmployeeDetails();
        employee2.displayEmployeeDetails();
        employee3.displayEmployeeDetails();
    }

}
