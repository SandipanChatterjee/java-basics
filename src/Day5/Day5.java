package Day5;

public class Day5 {
    public  static void main(String[] args) {
        Employee[] employees = {
                new FullTimeEmployee(1, "Alice", 5000),
                new ContractEmployee(2, "Bob", 20, 160)
        };

        for (Employee employee : employees) {
            System.out.println("Employee ID: " + employee.getId());
            System.out.println("Employee Name: " + employee.getName());
            System.out.println("Employee Salary: " + employee.calculateSalary());
            System.out.println("-------------------");

        }
    }
}
