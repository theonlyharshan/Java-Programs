import java.util.Scanner;

class AirportCheckInProcessing {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        
        int totalPassengers = 0;
        double totalBaggageCharges = 0.0;

        System.out.println("--- Airport Check-in Processing System ---");
        System.out.println("Enter passenger details below. Type 'close' as the passenger name to shut down the counter.\n");

        while (true) {
            System.out.print("Enter Passenger Name (or 'close' to stop): ");
            String name = scanner.nextLine();

            
            if (name.equalsIgnoreCase("close")) {
                break;
            }

            System.out.print("Enter Age: ");
            int age = scanner.nextInt();

            System.out.print("Enter Luggage Weight (kg): ");
            double weight = scanner.nextDouble();
            scanner.nextLine(); 

            // 1. Process Passenger Category
            String category;
            if (age < 12) {
                category = "Child";
            } else if (age <= 60) {
                category = "Adult";
            } else {
                category = "Senior Citizen";
            }

           
            double luggageCharge = 0.0;
            if (weight > 15) {
                if (weight <= 25) {
                    luggageCharge = 500.0;
                } else {
                    luggageCharge = 1000.0;
                }
            }

           
            totalPassengers++;
            totalBaggageCharges += luggageCharge;

           
            System.out.println("\n--- Boarding Details for " + name + " ---");
            System.out.println("Category:             " + category);
            System.out.printf("Extra Luggage Charge: ₹%.2f\n", luggageCharge);
            System.out.println("----------------------------------------\n");
        }

       
        System.out.println("======================================");
        System.out.println("         COUNTER CLOSED SUMMARY       ");
        System.out.println("======================================");
        System.out.println("Total Passengers Processed:  " + totalPassengers);
        System.out.printf("Total Baggage Fee Collected: ₹%.2f\n", totalBaggageCharges);
        System.out.println("======================================");

        scanner.close();
    }
}
