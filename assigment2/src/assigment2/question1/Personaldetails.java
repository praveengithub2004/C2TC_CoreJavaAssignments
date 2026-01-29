package assigment2.question1;

import java.util.Scanner;

public class Personaldetails {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Accepting inputs
        System.out.println("Enter Full Name with Initial:");
        String fullName = scanner.nextLine(); // 

        System.out.println("Enter Roll Number:");
        String rollNumber = scanner.nextLine(); // 

        System.out.println("Enter Grade:");
        char grade = scanner.next().charAt(0); // 

        System.out.println("Enter Percentage:");
        String percentage = scanner.next(); // 

        // Displaying output matching sample format
        System.out.println("\nSample Output:");
        System.out.println(fullName);
        System.out.println(rollNumber);
        System.out.println(grade);
        System.out.println(percentage+'%');
        
        scanner.close();
    }
}