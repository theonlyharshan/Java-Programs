class StudentDetails {

    String name;
    String department;
    int yearOfStudy;
    String registerNumber;

    
    StudentDetails(String name) {
        this.name = name;
        this.department = "Not Assigned";
        this.yearOfStudy = 1;
        this.registerNumber = "TEMP";
        
    }

   
    StudentDetails(String name, String department) {
        this(name);
        this.department = department;
        
    }

   
    StudentDetails(String name, String department,
                   int yearOfStudy, String registerNumber) {
        this(name, department);
        this.yearOfStudy = yearOfStudy;
        this.registerNumber = registerNumber;
        
    }

    
    void display() {
        System.out.println("Name            : " + name);
        System.out.println("Department      : " + department);
        System.out.println("Year of Study   : " + yearOfStudy);
        System.out.println("Register Number  : " + registerNumber);
        System.out.println("-----------------------------");
    }

    public static void main(String[] args) {

        // Object using Name-only constructor
        StudentDetails s1 = new StudentDetails("Harshan");

        // Object using Name and Department constructor
        StudentDetails s2 = new StudentDetails(
            "Rahul", "Computer Science"
        );

        // Object using all-fields constructor
        StudentDetails s3 = new StudentDetails(
            "Priya", "Information Technology", 2, "24IT101"
        );

        // Display all records
        System.out.println("Student 1:");
        s1.display();

        System.out.println("Student 2:");
        s2.display();

        System.out.println("Student 3:");
        s3.display();
    }
}