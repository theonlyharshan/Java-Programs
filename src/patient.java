class Patient {
    private int patientId;
    private String name;
    private int age;
    private String bloodGroup;
    private String contactNumber;

    // Constructor
    Patient(int patientId, String name, int age,
            String bloodGroup, String contactNumber) {

        this.patientId = patientId;
        this.name = name;
        this.bloodGroup = bloodGroup;
        this.contactNumber = contactNumber;

        if (age >= 0 && age <= 120) {
            this.age = age;
        } else {
            this.age = 0;
            System.out.println("Invalid age. Age set to 0.");
        }
    }

    // Getters
    public int getPatientId() {
        return patientId;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    // Setters
    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public void setAge(int age) {
        if (age >= 0 && age <= 120) {
            this.age = age;
        } else {
            System.out.println("Invalid age.");
        }
    }
}

public class patient {
    public static void main(String[] args) {

        Patient p = new Patient(
            101,
            "Harshan",
            20,
            "B+",
            "9876543210"
        );

        System.out.println("Patient ID: " + p.getPatientId());
        System.out.println("Name: " + p.getName());
        System.out.println("Age: " + p.getAge());
        System.out.println("Blood Group: " + p.getBloodGroup());
        System.out.println("Contact: " + p.getContactNumber());

        p.setContactNumber("9876501234");

        System.out.println("\nUpdated Contact: " +
                           p.getContactNumber());

        p.setAge(130);
    }
}