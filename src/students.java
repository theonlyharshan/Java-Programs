class Student {
    private int registerNumber;
    private String name;
    private String department;
    private int yearOfStudy;

    // Parameterized constructor
    Student(int registerNumber, String name, String department, int yearOfStudy) {
        this.registerNumber = registerNumber;
        this.name = name;
        this.department = department;
        this.yearOfStudy = yearOfStudy;
    }

    // Getters
    public int getRegisterNumber() {
        return registerNumber;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public int getYearOfStudy() {
        return yearOfStudy;
    }

    // Setter
    public void setYearOfStudy(int yearOfStudy) {
        this.yearOfStudy = yearOfStudy;
    }
}

public class students {
    public static void main(String[] args) {

        Student s = new Student(101, "Harshan", "CSE", 2);

        System.out.println("Register Number: " + s.getRegisterNumber());
        System.out.println("Name: " + s.getName());
        System.out.println("Department: " + s.getDepartment());
        System.out.println("Year: " + s.getYearOfStudy());

        s.setYearOfStudy(3);

        System.out.println("After Updating Year:");
        System.out.println("Year: " + s.getYearOfStudy());
    }
}