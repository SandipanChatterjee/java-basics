
package Day4;

public class Day4 {

    public static void main(String[] args) {

        // Create Employee objects
        Employee emp1 = new Employee(101, "Sandipan", 150000);

        Employee emp2 = new Employee(102, "Rahul", 120000);

        Employee emp3 = new Employee(103, "Amit", 75000);

        // Store objects in an array
        Employee[] employees = {emp1, emp2, emp3};

        // Display employee information
        for (Employee employee : employees) {

            System.out.println("\n-----------------------");

            employee.displayDetails();
        }

        // Update employee salary
        System.out.println("\nUpdating Sandipan's salary...");

        emp1.setMonthlySalary(160000);

        System.out.println("New annual salary: " + emp1.calculateAnnualSalary());
    }
}
