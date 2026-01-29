package com.assigment1.employees;

/**
 * Represents a Developer, a subclass of Employee.
 */
public class developer extends employee { // 
    // Additional attribute specific to Developer
    private String programmingLanguage;

    public developer(String name, int employeeId, double salary, String programmingLanguage) {
        super(name, employeeId, salary);
        this.programmingLanguage = programmingLanguage;
    }

    // Getter and setter for additional attribute 
    public String getProgrammingLanguage() {
        return programmingLanguage;
    }

    public void setProgrammingLanguage(String programmingLanguage) {
        this.programmingLanguage = programmingLanguage;
    }
}