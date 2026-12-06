
import java.util.Scanner;
import java.util.InputMismatchException;

public class DivisionExceptionHandling {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter dividend: ");
            int dividend = sc.nextInt();

            System.out.print("Enter divisor: ");
            int divisor = sc.nextInt();

            if (divisor == 0) {
                System.out.println("Cannot divide by zero");
            } else {
                int quotient = dividend / divisor;
                System.out.println("Result = " + quotient);
            }

        } catch (ArithmeticException e) {
            System.out.println("Exception: " + e.getMessage());

        } catch (InputMismatchException e) {
            System.out.println("Invalid Input");

        } finally {
            System.out.println("Program execution completed");
            sc.close();
        }
        System.out.println("**********************");
        System.out.println("Varshini Sankar");
        System.out.println("21172500204898");

    }
}
