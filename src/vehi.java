class Vehicle {
    private String vehicleNumber;
    private String vehicleModel;
    private double rentalChargePerDay;
    private boolean availabilityStatus;

    // Constructor
    Vehicle(String vehicleNumber, String vehicleModel,
            double rentalChargePerDay) {

        this.vehicleNumber = vehicleNumber;
        this.vehicleModel = vehicleModel;

        if (rentalChargePerDay > 0) {
            this.rentalChargePerDay = rentalChargePerDay;
        } else {
            this.rentalChargePerDay = 0;
        }

        this.availabilityStatus = true;
    }

    // Getter methods
    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public String getVehicleModel() {
        return vehicleModel;
    }

    public double getRentalChargePerDay() {
        return rentalChargePerDay;
    }

    public boolean getAvailabilityStatus() {
        return availabilityStatus;
    }

    // Setter for rental charge
    public void setRentalChargePerDay(double charge) {
        if (charge > 0) {
            rentalChargePerDay = charge;
        } else {
            System.out.println("Rental charge must be greater than 0.");
        }
    }

    // Book vehicle
    public void book() {
        if (availabilityStatus) {
            availabilityStatus = false;
            System.out.println("Vehicle booked successfully.");
        } else {
            System.out.println("Vehicle is not available.");
        }
    }

    // Return vehicle
    public void returnVehicle() {
        if (!availabilityStatus) {
            availabilityStatus = true;
            System.out.println("Vehicle returned successfully.");
        } else {
            System.out.println("Vehicle was not booked.");
        }
    }
}

public class vehi {
    public static void main(String[] args) {

        Vehicle v = new Vehicle(
            "TN01AB1234",
            "Toyota Innova",
            2500
        );

        System.out.println("Vehicle Number: " +
                           v.getVehicleNumber());

        System.out.println("Vehicle Model: " +
                           v.getVehicleModel());

        System.out.println("Rental Charge: " +
                           v.getRentalChargePerDay());

        System.out.println("Available: " +
                           v.getAvailabilityStatus());

        v.book();

        System.out.println("Available after booking: " +
                           v.getAvailabilityStatus());

        v.returnVehicle();

        System.out.println("Available after return: " +
                           v.getAvailabilityStatus());

        v.setRentalChargePerDay(-500);
    }
}