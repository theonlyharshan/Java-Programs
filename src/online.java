class Course {
    private int courseId;
    private String courseTitle;
    private double courseFee;
    private int maximumSeats;
    private int availableSeats;

    // Constructor
    Course(int courseId, String courseTitle,
           double courseFee, int maximumSeats) {

        this.courseId = courseId;
        this.courseTitle = courseTitle;
        this.courseFee = courseFee;
        this.maximumSeats = maximumSeats;
        this.availableSeats = maximumSeats;
    }

    // Enrollment method
    public void enroll() {
        if (availableSeats > 0) {
            availableSeats--;
            System.out.println("Enrollment successful.");
        } else {
            System.out.println("No seats available.");
        }
    }

    // Getters
    public int getCourseId() {
        return courseId;
    }

    public String getCourseTitle() {
        return courseTitle;
    }

    public double getCourseFee() {
        return courseFee;
    }

    public int getMaximumSeats() {
        return maximumSeats;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }
}

public class online {
    public static void main(String[] args) {

        Course c = new Course(
            101,
            "Java Programming",
            5000,
            3
        );

        System.out.println("Course ID: " + c.getCourseId());
        System.out.println("Course: " + c.getCourseTitle());
        System.out.println("Fee: " + c.getCourseFee());
        System.out.println("Maximum Seats: " + c.getMaximumSeats());
        System.out.println("Available Seats: " +
                           c.getAvailableSeats());

        c.enroll();
        c.enroll();

        System.out.println("\nAfter Enrollment:");
        System.out.println("Available Seats: " +
                           c.getAvailableSeats());
    }
}