import java.util.Scanner;

public class MallParkingFee {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Select Vehicle Type:");
        System.out.println("1. Bike");
        System.out.println("2. Car");
        System.out.println("3. Bus");
        System.out.print("Enter your choice (1-3): ");
        int vehicleChoice = scanner.nextInt();

        System.out.print("Enter parking duration in hours: ");
        double hours = scanner.nextDouble();

        double ratePerHour = 0;
        boolean validChoice = true;

        switch (vehicleChoice) {
            case 1:
                ratePerHour = 20;
                break;
            case 2:
                ratePerHour = 50;
                break;
            case 3:
                ratePerHour = 80;
                break;
            default:
                System.out.println("Invalid vehicle choice.");
                validChoice = false;
                break;
        }

        if (validChoice) {
            double totalFee = ratePerHour * hours;

            if (hours > 8) {
                double discount = totalFee * 0.10;
                totalFee -= discount;
                System.out.println("A 10% discount has been applied for parking over 8 hours.");
            }

            System.out.printf("The final parking fee is: ₹%.2f\n", totalFee);
        }

        scanner.close();
    }
}
