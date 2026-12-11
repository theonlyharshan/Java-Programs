import java.util.Scanner;

class EmployeePerformanceEvaluation {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Running counters for each category
        int countExcellent = 0;
        int countVeryGood = 0;
        int countGood = 0;
        int countNeedsImprovement = 0;

        char choice;

        do {
            System.out.print("Enter employee sales amount (₹): ");
            double sales = scanner.nextDouble();

            // Evaluate individual performance using an else-if ladder
            if (sales >= 100000) {
                System.out.println("Performance Category: Excellent");
                countExcellent++;
            } else if (sales >= 75000) {
                System.out.println("Performance Category: Very Good");
                countVeryGood++;
            } else if (sales >= 50000) {
                System.out.println("Performance Category: Good");
                countGood++;
            } else {
                System.out.println("Performance Category: Needs Improvement");
                countNeedsImprovement++;
            }

            System.out.print("Do you want to enter another employee? (y/n): ");
            choice = scanner.next().toLowerCase().charAt(0);
            System.out.println(); // Prints a blank line for readability

        } while (choice == 'y');

        // Display summary counts at the end
        System.out.println("=== Evaluation Summary ===");
        System.out.println("Excellent (₹1,00,000+): " + countExcellent);
        System.out.println("Very Good (₹75,000 - ₹99,999): " + countVeryGood);
        System.out.println("Good (₹50,000 - ₹74,999): " + countGood);
        System.out.println("Needs Improvement (Below ₹50,000): " + countNeedsImprovement);

        
    }
}
