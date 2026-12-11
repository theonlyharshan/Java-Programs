import java.util.Scanner;

public class UniversityAttendance {

    static void display(int[][] attendance) {

        System.out.println("\nAttendance Matrix");

        for (int[] row : attendance) {
            for (int value : row)
                System.out.print(value + " ");
            System.out.println();
        }
    }

    static void studentPercentage(int[][] attendance) {

        System.out.println("\nAttendance Percentage");

        for (int i = 0; i < attendance.length; i++) {

            int present = 0;

            for (int j = 0; j < attendance[i].length; j++)
                present += attendance[i][j];

            double percent = (double) present * 100 / attendance[i].length;

            System.out.println("Student " + (i + 1) + ": " + percent + "%");
        }
    }

    static int bestDay(int[][] attendance) {

        int max = -1;
        int day = 0;

        for (int j = 0; j < attendance[0].length; j++) {

            int present = 0;

            for (int i = 0; i < attendance.length; i++)
                present += attendance[i][j];

            if (present > max) {
                max = present;
                day = j;
            }
        }

        return day + 1;
    }

    static void eligibleStudents(int[][] attendance) {

        System.out.println("\nStudents with Attendance >=75%");

        for (int i = 0; i < attendance.length; i++) {

            int present = 0;

            for (int j = 0; j < attendance[i].length; j++)
                present += attendance[i][j];

            double percent = (double) present * 100 / attendance[i].length;

            if (percent >= 75)
                System.out.println("Student " + (i + 1));
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int students = sc.nextInt();

        int days = 5;

        int[][] attendance = new int[students][days];

        System.out.println("Enter attendance (1=Present, 0=Absent):");

        for (int i = 0; i < students; i++)
            for (int j = 0; j < days; j++)
                attendance[i][j] = sc.nextInt();

        display(attendance);

        studentPercentage(attendance);

        System.out.println("\nBest Attendance Day: Day " + bestDay(attendance));

        eligibleStudents(attendance);

        sc.close();
    }
}
