public class Employee {
    String employeeId;
    String nationalId;
    String name;
    String department;
    double salary;
    boolean remote;


    Employee(String employeeId, String nationalId, String name,
             String department, double salary, boolean remote) {
        this.employeeId = employeeId;
        this.nationalId = nationalId;
        this.name = name;
        this.department = department;
        this.salary = salary;
        this.remote = remote;
    }

    void displayEmployeeData() {
        System.out.println("EmployeeID: " + employeeId);
        System.out.println("NationalID: " + nationalId);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Salary: " + salary + " TL");
        System.out.println("Remote: " + (remote ? "Yes" : "No"));
        System.out.println("**************");
    }
}
