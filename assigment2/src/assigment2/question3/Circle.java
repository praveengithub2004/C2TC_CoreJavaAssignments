package assigment2.question3;

import java.util.Scanner;

class Circle {
    // Data members [cite: 41]
    double radius; // [cite: 42]
    String colour; // [cite: 43]

    // Method to get input [cite: 45]
    public void getInput() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter Radius: ");
        radius = scanner.nextDouble();
        System.out.print("Enter Colour: ");
        colour = scanner.next();
    }

    // Method to calculate and display area [cite: 46]
    public void calcArea() {
        double area = Math.PI * radius * radius;
        System.out.println("Colour of Circle: " + colour);
        System.out.println("Area of Circle: " + area);
    }

    public static void main(String[] args) {
        Circle c = new Circle();
        c.getInput();
        c.calcArea();
    }
}