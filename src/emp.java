class Employee {
    private int employeeId;
    private String name;
    private String email;
    private String phoneNumber;

    // Constructor
    Employee(int employeeId, String name, String email, String phoneNumber) {
        this.employeeId = employeeId;
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    // Getters
    public int getEmployeeId() {
        return employeeId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
}

public class emp {
    public static void main(String[] args) {

        Employee e = new Employee(
            101,
            "Harshan",
            "harshan@gmail.com",
            "9876543210"
        );

        System.out.println("Employee ID: " + e.getEmployeeId());
        System.out.println("Name: " + e.getName());
        System.out.println("Email: " + e.getEmail());
        System.out.println("Phone: " + e.getPhoneNumber());

        // Updating details
        e.setEmail("newmail@gmail.com");
        e.setPhoneNumber("9876501234");

        System.out.println("\nUpdated Details:");
        System.out.println("Email: " + e.getEmail());
        System.out.println("Phone: " + e.getPhoneNumber());
    }
}