class FlightDetails {

    String flightNumber;
    String source;
    String destination;
    String departureTime;
    double fare;

    
    FlightDetails(String flightNumber, String source, String destination,
                  String departureTime, double fare) {

        this.flightNumber = flightNumber;
        this.source = source;
        this.destination = destination;
        this.departureTime = departureTime;
        this.fare = fare;
    }

    
    FlightDetails(String source, String destination) {
        this("FL000", source, destination, "10:00 AM", 5000.0);
    }

    
    void display() {
        System.out.println("Flight Number  : " + flightNumber);
        System.out.println("Source         : " + source);
        System.out.println("Destination    : " + destination);
        System.out.println("Departure Time : " + departureTime);
        System.out.println("Fare           : Rs. " + fare);
        System.out.println("-----------------------------");
    }

    public static void main(String[] args) {

        // Object using fully parameterized constructor
        FlightDetails f1 = new FlightDetails(
            "AI101", "Chennai", "Delhi", "08:30 AM", 7500
        );

        // Object using short constructor
        FlightDetails f2 = new FlightDetails(
            "Coimbatore", "Mumbai"
        );

        // Object using fully parameterized constructor
        FlightDetails f3 = new FlightDetails(
            "6E205", "Bangalore", "Kolkata", "02:00 PM", 6200
        );

        System.out.println("Flight 1:");
        f1.display();

        System.out.println("Flight 2:");
        f2.display();

        System.out.println("Flight 3:");
        f3.display();
    }
}