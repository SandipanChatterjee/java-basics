package Day5;

public class ContractEmployee extends  Employee{
    private double hourlyRate;
    private int hoursWorked;

    public ContractEmployee(int id, String name, double hourlyRate, int hoursWorked) {
        super(id, name);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculateSalary() {
        return hourlyRate * hoursWorked;
    }
}
