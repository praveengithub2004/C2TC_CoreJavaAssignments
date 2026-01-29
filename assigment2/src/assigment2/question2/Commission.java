package assigment2.question2;

import java.util.Scanner;

class Commission {
    // Data Members [cite: 33]
    String name;
    String address;
    String phone;
    double salesAmount;

    // Method to accept details [cite: 35]
    public void acceptDetails() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter Name: ");
        name = scanner.nextLine();
        System.out.print("Enter Address: ");
        address = scanner.nextLine();
        System.out.print("Enter Phone: ");
        phone = scanner.nextLine();
        System.out.print("Enter Sales Amount: ");
        salesAmount = scanner.nextDouble();
    }

    // Method to calculate commission [cite: 36]
    public void calculateCommission() {
        double commission = 0;
        
        if (salesAmount >= 100000) {
            commission = salesAmount * 0.10; // 10% [cite: 36]
        } else if (salesAmount >= 50000) {
            commission = salesAmount * 0.05; // 5% [cite: 37]
        } else if (salesAmount >= 30000) {
            commission = salesAmount * 0.03; // 3% [cite: 37]
        } else {
            commission = 0; // No commission [cite: 38]
        }

        System.out.println("Commission: " + (long)commission);
    }

    public static void main(String[] args) {
        // 1. Demonstrate Student Constructor (from Part A)
        Student s = new Student(); 

        // 2. Demonstrate Commission Calculation
        Commission c = new Commission();
        c.acceptDetails();      // [cite: 39]
        c.calculateCommission(); // [cite: 39]
    }
}