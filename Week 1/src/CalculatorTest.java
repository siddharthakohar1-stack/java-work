//Siddhartha Kohar
//ID= 116234
import java.util.Scanner;

class GeometeryCalculator {

    // Area of circle
    public static double calculateArea(double radius) {
        return 3.14 * radius * radius;
    }

    // Area of rectangle
    public static double calculateArea(double length, double width) {
        return length * width;
    }

    // Area of triangle
    public static double calculateArea(double base, double height, String shapeType) {

        if (shapeType.equalsIgnoreCase("triangle")) {
            return 0.5 * base * height;
        }

        return 0;
    }
}

public class CalculatorTest {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Circle
        System.out.print("Enter radius of circle: ");
        double radius = input.nextDouble();

        // Rectangle
        System.out.print("Enter length of rectangle: ");
        double length = input.nextDouble();

        System.out.print("Enter width of rectangle: ");
        double width = input.nextDouble();

        // Triangle
        System.out.print("Enter base of triangle: ");
        double base = input.nextDouble();

        System.out.print("Enter height of triangle: ");
        double height = input.nextDouble();

        // Calling overloaded methods
        double circleArea = GeometeryCalculator.calculateArea(radius);

        double rectangleArea =
                GeometeryCalculator.calculateArea(length, width);

        double triangleArea =
                GeometeryCalculator.calculateArea(base, height, "triangle");

        // Display results
        System.out.println("\n--- Areas ---");

        System.out.println("Circle Area = " + circleArea);

        System.out.println("Rectangle Area = " + rectangleArea);

        System.out.println("Triangle Area = " + triangleArea);

        input.close();
    }
}
