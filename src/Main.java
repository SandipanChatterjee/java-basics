public class Main {

    public static void main(String[] args) {

        String employeeName = "Sandipan";
        double monthlySalary = 150000.00;

        double annualSalary = monthlySalary * 12;

        String category;

        if (annualSalary > 1500000) {
            category = "Premium";

        } else if (annualSalary >= 1000000) {
            category = "Standard";

        } else {
            category = "Entry";
        }

        System.out.println("Employee: " + employeeName);
        System.out.println("Annual Salary: " + annualSalary);

        System.out.println(
                "Salary above 10 lakhs: " + (annualSalary > 1000000)
        );

        System.out.println("Category: " + category);

        System.out.println("\nCounting:");

        for (int i = 1; i <= 5; i++) {
            System.out.println(i);
        }
    }
}