package com.assigment1.employees;

/**
 * Represents a Manager, a subclass of Employee.
 */
public class manager extends employee { // 
    // Additional attribute specific to Manager
    private int teamSize;

    public manager(String name, int employeeId, double salary, int teamSize) {
        super(name, employeeId, salary);
        this.teamSize = teamSize;
    }

    // Getter and setter for additional attribute 
    public int getTeamSize() {
        return teamSize;
    }

    public void setTeamSize(int teamSize) {
        this.teamSize = teamSize;
    }
}