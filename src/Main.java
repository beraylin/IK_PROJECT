public class Main {
    public static void main(String[] args) {

        Department customerSupport = new Department("Customer Support");

        Employee e1 = new Employee("EMP-001", "11111111111", "Emma Watson", "Customer Support", 85000, true);
        Employee e2 = new Employee("EMP-002", "22222222222", "Tom Hanks", "Customer Support", 80000, true);
        Employee e3 = new Employee("EMP-003", "33333333333", "Javier Bardem", "Customer Support", 92000, false);

        customerSupport.addEmployee(e1);
        customerSupport.addEmployee(e2);
        customerSupport.addEmployee(e3);

        customerSupport.displayAllEmployees();
    }
}
