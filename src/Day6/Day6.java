
package Day6;
import java.util.*;


public class Day6 {

    // Employee model
    static class Employee {

        private final int id;
        private final String name;
        private final String department;
        private final double salary;

        public Employee(int id, String name, String department, double salary) {

            if (id <= 0) {
                throw new IllegalArgumentException("Invalid employee ID");
            }

            if (name == null || name.isBlank()) {
                throw new IllegalArgumentException("Name cannot be empty");
            }

            if (department == null || department.isBlank()) {
                throw new IllegalArgumentException("Department cannot be empty");
            }

            if (salary < 0) {
                throw new IllegalArgumentException("Salary cannot be negative");
            }

            this.id = id;
            this.name = name;
            this.department = department;
            this.salary = salary;
        }

        public int getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public String getDepartment() {
            return department;
        }

        public double getSalary() {
            return salary;
        }

        @Override
        public String toString() {
            return id + " | " + name + " | " +
                    department + " | " + salary;
        }
    }

    public static void main(String[] args) {

        // 1. Create collections
        List<Employee> employees = new ArrayList<>();

        Set<String> departments = new HashSet<>();

        Map<Integer, Employee> employeeMap = new HashMap<>();

        // 2. Add employee records
        try {

            employees.add(new Employee(101, "Sandipan", "IT", 150000));
            employees.add(new Employee(102, "Rahul", "HR", 120000));
            employees.add(new Employee(103, "Amit", "IT", 75000));
            employees.add(new Employee(104, "Sam", "Finance", 90000));

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
            return;
        }

        // YOUR TASKS START HERE

        // Task 1: Populate departments and employeeMap

        for (Employee employee : employees) {

            departments.add(employee.getDepartment());

            employeeMap.put(employee.getId(), employee);

        }


        // Task 2: Print all employees

        for(Employee employee : employees) {
            System.out.println(employee);
        }


        // Task 3: Display unique departments
        for(String department : departments) {
            System.out.println(department);
        }


        // Task 4: Find employee by ID using Optional


        // Task 5: Filter IT employees using Streams

        List <Employee> itEmployees = employees.stream()
                .filter(emp -> emp.getDepartment().equalsIgnoreCase("IT"))
                .toList();


        // Task 6: Find employees earning more than 100000
        List <Employee> highEarners = employees.stream()
                .filter(emp -> emp.getSalary() > 100000)
                .toList();


        // Task 7: Calculate average employee salary
        double averageSalary = employees.stream()
                .mapToDouble(Employee::getSalary)
                .average()
                .orElse(0.0);

    }

    // Task 8: Create a generic method that prints a List of any type
    public static <T> void printList(List<T> list) {
        for (T item : list) {
            System.out.println(item);
        }
    }

    // Task 9: Create a method that searches for an employee by ID
    // Return Optional<Employee>
    public static Optional<Employee> findEmployeeById(Map<Integer, Employee> employeeMap, int id) {
        return Optional.ofNullable(employeeMap.get(id));
    }

}
