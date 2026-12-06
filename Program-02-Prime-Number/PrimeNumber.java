
import java.util.Scanner;

public class PrimeNumber {

    static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }

        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number or range: ");
        String input = sc.nextLine().trim();

        String[] values = input.split("\\s+");

        try {
            if (values.length == 1) {

                int n = Integer.parseInt(values[0]);

                if (isPrime(n)) {
                    System.out.println(n + " is Prime");
                } else {
                    System.out.println(n + " is Not Prime");
                }

            } else if (values.length == 2) {

                int start = Integer.parseInt(values[0]);
                int end = Integer.parseInt(values[1]);

                System.out.print("Prime numbers between "
                        + start + " and " + end + ": ");

                boolean found = false;

                for (int i = start + 1; i < end; i++) {
                    if (isPrime(i)) {
                        System.out.print(i + " ");
                        found = true;
                    }
                }

                if (!found) {
                    System.out.print("None");
                }

                System.out.println();

            } else {
                System.out.println(
                        "Invalid input! Please enter a valid integer."
                );
            }

        } catch (NumberFormatException e) {
            System.out.println(
                    "Invalid input! Please enter a valid integer."
            );
        }

        sc.close();
    }
}
