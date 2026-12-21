
package Day4;

public class Employee {

    // Private fields: encapsulation
    private final int id;
    private String name;
    private double monthlySalary;

    // Parameterized constructor
    public Employee(int id, String name, double monthlySalary) {

        if (id <= 0) {
            throw new IllegalArgumentException("Invalid employee ID");
        }

        this.id = id;
        setName(name);
        setMonthlySalary(monthlySalary);
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getMonthlySalary() {
        return monthlySalary;
    }

    // Setters
    public void setName(String name) {

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }

        this.name = name.trim();
    }

    public void setMonthlySalary(double monthlySalary) {

        if (monthlySalary < 0) {
            throw new IllegalArgumentException("Salary cannot be negative");
        }

        this.monthlySalary = monthlySalary;
    }

    // Instance method
    public double calculateAnnualSalary() {
        return monthlySalary * 12;
    }

    // Instance method
    public String getSalaryCategory() {

        double annualSalary = calculateAnnualSalary();

        if (annualSalary > 1500000) {
            return "Premium";
        } else if (annualSalary >= 1000000) {
            return "Standard";
        } else {
            return "Entry";
        }
    }

    public void displayDetails() {

        System.out.println("Employee ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Monthly Salary: " + monthlySalary);
        System.out.println("Annual Salary: " + calculateAnnualSalary());
        System.out.println("Category: " + getSalaryCategory());
    }
}
