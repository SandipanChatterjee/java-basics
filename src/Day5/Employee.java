package Day5;

public abstract class Employee implements Payable {
    /*
    *   - id
        - name
        - Constructor
        - Getters
        - Abstract method calculateSalary()
        - Concrete method displayDetails()
    * */

    private int id;
    private String name;
    public Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    @Override
    public abstract double calculateSalary();

    public void displayDetails() {
        System.out.println("Employee ID: " + id);
        System.out.println("Employee Name: " + name);
        System.out.println("Salary: " + calculateSalary());
    }
}