import java.util.*;
import java.lang.*;
import java.io.*;

abstract class Shape {
    abstract double getArea();
    abstract double getPerimeter();
}

class Rectangle extends Shape {
    private double length;
    private double width;

    Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    double getArea() {
        return length * width;
    }

    @Override
    double getPerimeter() {
        return 2 * (length + width);
    }
}

class Circle extends Shape {
    private double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    double getArea() {
        return Math.PI * radius * radius;
    }

    @Override
    double getPerimeter() {
        return 2 * Math.PI * radius;
    }
}

class Codechef
{
    public static void main (String[] args) throws java.lang.Exception
    {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;

        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            String type = sc.next();
            Shape shape;

            if (type.equals("Rectangle")) {
                double length = sc.nextDouble();
                double width = sc.nextDouble();
                shape = new Rectangle(length, width);
            } else {
                double radius = sc.nextDouble();
                shape = new Circle(radius);
            }

            System.out.printf("Area: %.2f, Perimeter: %.2f%n", shape.getArea(), shape.getPerimeter());
        }
    }
}