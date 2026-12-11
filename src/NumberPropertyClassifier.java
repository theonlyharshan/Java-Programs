import java.util.Scanner;

public class NumberPropertyClassifier {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Running totals
        int totalNumbers = 0;
        int primeCount = 0;
        int evenCount = 0;

        System.out.println("--- Number Property Classifier ---");
        System.out.println("Enter positive integers to analyze.");
        System.out.println("Enter -1 to stop the program.\n");

        while (true) {
            System.out.print("Enter a positive integer (or -1 to stop): ");
            int number = scanner.nextInt();

            // Sentinel check to exit the loop
            if (number == -1) {
                break;
            }

            // Validation for positive integers as required by the prompt
            if (number <= 0) {
                System.out.println("Please enter a valid positive integer greater than 0.");
                continue;
            }

            // 1. Increment total numbers processed
            totalNumbers++;

            // 2. Determine Even or Odd
            String parity;
            if (number % 2 == 0) {
                parity = "Even";
                evenCount++;
            } else {
                parity = "Odd";
            }

            // 3. Determine Positive or Negative (Since input is validated, it's always positive)
            String sign = "Positive";

            // 4. Determine Prime or Composite using a nested loop
            String primality = "Composite";
            if (number == 1) {
                primality = "Neither Prime nor Composite";
            } else {
                boolean isPrime = true;
                // Nested loop to test factors up to the square root of the number
                for (int i = 2; i <= Math.sqrt(number); i++) {
                    if (number % i == 0) {
                        isPrime = false;
                        break; // Factor found, exit nested loop
                    }
                }
                if (isPrime) {
                    primality = "Prime";
                    primeCount++;
                }
            }

            // Display individual number properties
            System.out.println("Properties for " + number + ":");
            System.out.println(" -> Parity:    " + parity);
            System.out.println(" -> Sign:      " + sign);
            System.out.println(" -> Primality: " + primality);
            System.out.println(); // Blank line for readability
        }

        // Summary report displayed at the end
        System.out.println("=================================");
        System.out.println("        FINAL SUMMARY            ");
        System.out.println("=================================");
        System.out.println("Total numbers entered: " + totalNumbers);
        System.out.println("Total prime numbers:   " + primeCount);
        System.out.println("Total even numbers:    " + evenCount);
        System.out.println("=================================");

        
    }
}
