 import java.util.Scanner;

abstract class Shape {

    abstract void calculateArea();
}

class Circle extends Shape {
    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    void calculateArea() {
        double area = Math.PI * radius * radius;
        System.out.println("Area of Circle: " + area);
    }
}

class Rectangle extends Shape {
    double length, breadth;

    Rectangle(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    @Override
    void calculateArea() {
        double area = length * breadth;
        System.out.println("Area of Rectangle: " + area);
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Circle");
        System.out.println("2. Rectangle");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        Shape shape;

        if (choice == 1) {
            System.out.print("Enter radius: ");
            double radius = sc.nextDouble();

            shape = new Circle(radius);
            shape.calculateArea();

        } else if (choice == 2) {
            System.out.print("Enter length: ");
            double length = sc.nextDouble();

            System.out.print("Enter breadth: ");
            double breadth = sc.nextDouble();

            shape = new Rectangle(length, breadth);
            shape.calculateArea();

        } else {
            System.out.println("Invalid choice!");
        }

        sc.close();
    }
}