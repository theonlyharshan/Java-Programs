package pakage.college; 

public class student {

    public String name;
    public int rollNumber;


    public student(String name, int rollNumber) {
        this.name = name;
        this.rollNumber = rollNumber;
    }


    public void displayInfo() {
        System.out.println("Student Details:");
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNumber);
    }
}
