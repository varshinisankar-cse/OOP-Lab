
import java.util.Scanner;
import java.text.DecimalFormat;

public class AreaCalculator {

    static final double PI = 3.14;

    double calculateCircleArea(double radius) {
        return PI * radius * radius;
    }

    double calculateRectangleArea(double length, double width) {
        return length * width;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("0.##");

        AreaCalculator obj = new AreaCalculator();

        System.out.println("AREA CALCULATOR");
        System.out.print("Enter radius: ");
        double radius = sc.nextDouble();

        System.out.print("Enter length: ");
        double length = sc.nextDouble();

        System.out.print("Enter width: ");
        double width = sc.nextDouble();

        if (radius < 0 || length < 0 || width < 0) {
            System.out.println("Invalid input! Dimensions cannot be negative.");
        } else {

            double circleArea = obj.calculateCircleArea(radius);
            double rectangleArea = obj.calculateRectangleArea(length, width);

            System.out.println("Area of Circle = " + df.format(circleArea));
            System.out.println("Area of Rectangle = " + df.format(rectangleArea));
        }
        System.out.println("*****************");
        System.out.println("Varshini Sankar");
        System.out.println("2117250020498");
        System.out.println("******************");
        sc.close();
    }
}
