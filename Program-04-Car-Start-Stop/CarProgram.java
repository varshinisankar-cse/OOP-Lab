
import java.util.Scanner;

class Car {

    String model;
    String color;

    // Constructor
    Car(String model, String color) {
        this.model = model;
        this.color = color;
    }

    // Default constructor
    Car() {
    }

    // Start method
    void start() {
        System.out.println(model + " (" + color + ") has started.");
    }

    // Stop method
    void stop() {
        System.out.println(model + " (" + color + ") has stopped.");
    }
}

public class CarProgram {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("CAR START AND STOP SYSTEM");
        System.out.println("1. Normal requirement");
        System.out.println("2. Default values");
        System.out.println("3. Different attribute values");
        System.out.println("4. Multiple objects");
        System.out.println("5. Start without stop");
        System.out.println("6. Stop without start");
        System.out.println("7. Modify attribute");
        System.out.println("8. Empty string");
        System.out.println("9. Repeated method call");
        System.out.println("10. Sequential method calls");

        System.out.print("Enter test case number: ");
        int choice = sc.nextInt();

        switch (choice) {

            case 1:
                Car c1 = new Car("Tesla Model 3", "Red");
                c1.start();
                c1.stop();
                break;

            case 2:
                Car c2 = new Car();
                c2.start();
                break;

            case 3:
                Car c3 = new Car("Honda Civic", "Blue");
                c3.start();
                break;

            case 4:
                Car c4 = new Car("BMW X5", "Black");
                Car c5 = new Car("Audi A4", "White");
                c4.start();
                c5.start();
                break;

            case 5:
                Car c6 = new Car("Maruti Swift", "Grey");
                c6.start();
                break;

            case 6:
                Car c7 = new Car("Hyundai Creta", "Silver");
                c7.stop();
                break;

            case 7:
                Car c8 = new Car("Kia Seltos", "Red");
                c8.start();
                c8.color = "Blue";
                c8.start();
                break;

            case 8:
                Car c9 = new Car("", "");
                c9.start();
                break;

            case 9:
                Car c10 = new Car("Tesla Model 3", "Red");
                c10.start();
                c10.start();
                break;

            case 10:
                Car c11 = new Car("Tesla Model 3", "Red");
                c11.start();
                c11.stop();
                c11.start();
                break;

            default:
                System.out.println("Invalid test case");
        }
        System.out.println("******************");
        System.out.println("Varshini Sankar");
        System.out.println("2117250020498");
        System.out.println("******************");
        sc.close();
    }
}
