
package Day3;

public class Day3 {

    public static void main(String[] args) {

        String[] employeeNames = {
                "Sandipan",
                "Rahul",
                "Amit"
        };

        double[] monthlySalaries = {
                150000,
                120000,
                75000
        };

        // 1. Validate that both arrays have the same length
        if (employeeNames.length != monthlySalaries.length) {
            System.out.println("Employee and salary counts do not match");
            return;
        }

        if (employeeNames.length == 0) {
            System.out.println("No employees found");
            return;
        }

        System.out.println("========== EMPLOYEE SALARY REPORT ==========");

        // 2. Iterate through employees and print individual reports
        for (int i = 0; i < employeeNames.length; i++) {

            printEmployeeReport(
                    employeeNames[i],
                    monthlySalaries[i]
            );
        }

        System.out.println("============================================");

        // 3. Calculate and print average annual salary
        double averageSalary =
                calculateAverageAnnualSalary(monthlySalaries);

        System.out.println("Average Annual Salary: " + averageSalary);
    }

    // Method 1: Calculate annual salary
    public static double calculateAnnualSalary(double monthlySalary) {

        return monthlySalary * 12;
    }

    // Method 2: Determine employee salary category
    public static String getSalaryCategory(double annualSalary) {

        if (annualSalary > 1500000) {
            return "Premium";

        } else if (annualSalary >= 1000000) {
            return "Standard";

        } else {
            return "Entry";
        }
    }

    // Method 3: Print individual employee report
    public static void printEmployeeReport(
            String name,
            double monthlySalary
    ) {

        double annualSalary = calculateAnnualSalary(monthlySalary);

        String category = getSalaryCategory(annualSalary);

        System.out.println("\nEmployee: " + name);
        System.out.println("Monthly Salary: " + monthlySalary);
        System.out.println("Annual Salary: " + annualSalary);
        System.out.println("Category: " + category);
    }

    // Method 4: Calculate average annual salary
    public static double calculateAverageAnnualSalary(
            double[] monthlySalaries
    ) {

        if (monthlySalaries.length == 0) {
            return 0;
        }

        double totalAnnualSalary = 0;

        for (double monthlySalary : monthlySalaries) {

            totalAnnualSalary += calculateAnnualSalary(monthlySalary);
        }

        return totalAnnualSalary / monthlySalaries.length;
    }
}
