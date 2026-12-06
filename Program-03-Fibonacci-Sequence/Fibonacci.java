
import java.util.Scanner;

public class Fibonacci {

    static int functionCalls = 0;

    // Recursive Fibonacci function
    static int fibonacci(int n) {
        functionCalls++;

        if (n == 0) {
            return 0;
        }

        if (n == 1) {
            return 1;
        }

        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("FIBONACCI USING RECURSION");
        System.out.println("1. Generate Fibonacci Sequence");
        System.out.println("2. Find Fibonacci Value");
        System.out.println("3. Count Function Calls");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        System.out.print("Enter the number: ");
        int n = sc.nextInt();

        if (n < 0 || (choice == 1 && n == 0)) {
            System.out.println("Invalid input");
        }

        else if (choice == 1) {

            for (int i = 0; i < n; i++) {
                System.out.print(fibonacci(i) + " ");
            }

            System.out.println();
        }

        else if (choice == 2) {

            functionCalls = 0;
            int result = fibonacci(n);

            System.out.println("Fibonacci value = " + result);
        }

        else if (choice == 3) {

            functionCalls = 0;
            fibonacci(n);

            System.out.println("Function Calls = " + functionCalls);
        }

        else {
            System.out.println("Invalid choice");
        }
        System.out.println("**************");
        System.out.println("Varshini Sankar");
        System.out.println("2117250020498");
        System.out.println("***************");

        sc.close();
    }
}
