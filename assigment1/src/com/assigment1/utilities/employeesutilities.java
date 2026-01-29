package com.assigment1.utilities;

import com.assigment1.employees.developer;
import com.assigment1.employees.employee;
import com.assigment1.employees.manager;

/**
 * Utility class to perform operations on Employee objects.
 * Demonstrates accessing public methods from a different package.
 */
public class employeesutilities { // 

    /**
     * Prints the details of any Employee object.
     * Accepts Employee, Manager, or Developer due to polymorphism.
     * @param emp The employee object to print.
     */
    public void printEmployeeDetails(employee emp) { // 
        // We can access public methods (getName, getSalary) from the employees package
        System.out.println("ID: " + emp.getEmployeeId());
        System.out.println("Name: " + emp.getName());
        System.out.println("Salary: $" + emp.getSalary());

        // Check for specific subclasses to access their unique methods
        if (emp instanceof manager) {
            System.out.println("Role: Manager");
            System.out.println("Team Size: " + ((manager) emp).getTeamSize());
        } else if (emp instanceof developer) {
            System.out.println("Role: Developer");
            System.out.println("Main Language: " + ((developer) emp).getProgrammingLanguage());
        }
        System.out.println("-----------------------------");
    }

    /**
     * Calculates a bonus based on salary.
     * @param emp The employee to calculate bonus for.
     * @param percentage The bonus percentage.
     */
    public void calculateBonus(employee emp, double percentage) {
        double bonus = emp.getSalary() * (percentage / 100);
        System.out.println("Bonus for " + emp.getName() + ": $" + bonus);
    }
}