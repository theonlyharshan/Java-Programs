import java.util.Scanner;

public class CollegeAdmissionEligibility {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Tracking variables
        int totalEligibleStudents = 0;
        double highestAverageScore = 0.0;

        char choice;

        System.out.println("--- College Admission Eligibility System ---\n");

        do {
            System.out.print("Enter Mathematics Marks: ");
            double math = scanner.nextDouble();

            System.out.print("Enter Physics Marks: ");
            double physics = scanner.nextDouble();

            System.out.print("Enter Chemistry Marks: ");
            double chemistry = scanner.nextDouble();

            // Calculate the average score
            double average = (math + physics + chemistry) / 3.0;

            // Apply eligibility rules using logical operators (&&)
            boolean isIndividualPassing = (math >= 50 && physics >= 50 && chemistry >= 50);
            boolean isAveragePassing = (average >= 70);

            System.out.printf("Applicant's Average Score: %.2f\n", average);

            if (isIndividualPassing && isAveragePassing) {
                System.out.println("Status: Eligible");
                totalEligibleStudents++;
            } else {
                System.out.println("Status: Not Eligible");
            }

            // Track the running highest average among all applicants
            if (average > highestAverageScore) {
                highestAverageScore = average;
            }

            System.out.print("\nDo you want to process another applicant? (y/n): ");
            choice = scanner.next().toLowerCase().charAt(0);
            System.out.println(); // Blank line for spacing

        } while (choice == 'y');

        // Display the final summary report
        System.out.println("======================================");
        System.out.println("            FINAL SUMMARY             ");
        System.out.println("======================================");
        System.out.println("Total Eligible Students: " + totalEligibleStudents);
        System.out.printf("Highest Average Score:   %.2f\n", highestAverageScore);
        System.out.println("======================================");

        scanner.close();
    }
}
