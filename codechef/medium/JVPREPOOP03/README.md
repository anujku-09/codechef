# JVPREPOOP03

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Shape It Up

You’re designing a simple drawing toolkit, and your first task is to create a system that models different shapes using  **OOP principles**.

Create a class hierarchy where:

- Shape is the base abstract class that declares two methods: double getArea() double getPerimeter()
- Implement two child classes: Rectangle with fields length and width Circle with field radius

Each subclass should implement the area and perimeter methods accordingly.

### Input Format
- First line: Number of shapes N
- Next N lines: Each line defines a shape in this format: Rectangle length width Circle radius
### Output Format
- For each shape, print its area and perimeter on a new line (rounded to 2 decimal places).
### Sample 1:
Input
Output

```
2
Rectangle 4 5
Circle 3

```

```
Area: 20.00, Perimeter: 18.00
Area: 28.27, Perimeter: 18.85

```

### Sample 2:
Input
Output

```
1
Rectangle 7.5 2.5

```

```
Area: 18.75, Perimeter: 20.00

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-14T18:27:59.524Z  

```java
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
```

---

[View on CodeChef](https://www.codechef.com/problems/JVPREPOOP03)