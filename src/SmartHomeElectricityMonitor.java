import java.util.Scanner;

class SmartHomeElectricityMonitor {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of days in the month: ");
        int totalDays = scanner.nextInt();

        
        if (totalDays <= 0) {
            System.out.println("Invalid number of days. Program terminating.");
            
        }

        
        double totalUnits = 0;
        double maxUnits = Double.MIN_VALUE; 
        int highConsumptionDays = 0;

        
        for (int day = 1; day <= totalDays; day++) {
            System.out.print("Enter units consumed for Day " + day + ": ");
            double dailyUnits = scanner.nextDouble();

           
            if (dailyUnits < 0) {
                System.out.println("Units cannot be negative. Please re-enter for Day " + day + ".");
                day--; // Decrement loop counter to retry current day
                continue;
            }

            // Update running total
            totalUnits += dailyUnits;

            // Update running maximum
            if (dailyUnits > maxUnits) {
                maxUnits = dailyUnits;
            }

            // Update threshold count (exceeded 15 units)
            if (dailyUnits > 15) {
                highConsumptionDays++;
            }
        }

        // Calculations
        double averageConsumption = totalUnits / totalDays;
        boolean qualifiesForIncentive = averageConsumption < 10;

        // Display results
        System.out.println("\n======================================");
        System.out.println("       MONTHLY ELECTRICITY REPORT     ");
        System.out.println("======================================");
        System.out.printf("Total Units Consumed:         %.2f units\n", totalUnits);
        System.out.printf("Average Daily Consumption:    %.2f units/day\n", averageConsumption);
        System.out.printf("Highest Daily Consumption:    %.2f units\n", maxUnits);
        System.out.println("Days Exceeding 15 Units:      " + highConsumptionDays + " day(s)");
        
        System.out.print("Energy-Saving Incentive:      ");
        if (qualifiesForIncentive) {
            System.out.println("QUALIFIED (Average is below 10 units/day)");
        } else {
            System.out.println("NOT QUALIFIED (Average is 10 units/day or above)");
        }
        System.out.println("======================================");

        scanner.close();
    }
}
