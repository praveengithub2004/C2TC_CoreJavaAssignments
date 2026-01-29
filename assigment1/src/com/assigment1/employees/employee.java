package com.assigment1.employees;

/**
 * Represents a generic employee.
 * Demonstrates the use of private access modifiers for encapsulation.
 */
public class employee {
    // Private attributes: Accessible only within this class 
    private String name;
    private int employeeId;
    private double salary;

    /**
     * Constructor to initialize an Employee.
     * @param name The name of the employee
     * @param employeeId The unique ID of the employee
     * @param salary The salary of the employee
     */
    public employee(String name, int employeeId, double salary) {
        this.name = name;
        this.employeeId = employeeId;
        this.salary = salary;
    }

    // Public getters and setters to access private attributes 

    /**
     * Gets the employee's name.
     * @return The name string.
     */
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }
}