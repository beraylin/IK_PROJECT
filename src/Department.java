public class Department {
    String name;
    Employee[] employees = new Employee[5];
    int count = 0; //

    Department(String name) {
        this.name = name;
    }

    void addEmployee(Employee e) {
        employees[count] = e;
        count++;
    }
    void displayAllEmployees() {
        System.out.println("Departman:" + name);
        System.out.println("==========================");
        for (int i=0; i<count; i++) {
            employees[i].displayEmployeeData();
        }
    }
}
