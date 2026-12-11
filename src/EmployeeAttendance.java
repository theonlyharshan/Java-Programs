import java.util.Scanner;

public class EmployeeAttendance {

    static void display(int[] attendance) {
        System.out.println("\nAttendance Record:");
        for (int value : attendance)
            System.out.print(value + " ");
        System.out.println();
    }

    static int presentCount(int[] attendance) {
        int count = 0;
        for (int value : attendance) {
            if (value == 1)
                count++;
        }
        return count;
    }

    static double percentage(int present, int totalDays) {
        return (double) present * 100 / totalDays;
    }

    static boolean eligible(double percent) {
        return percent >= 75;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of working days: ");
        int days = sc.nextInt();

        int[] attendance = new int[days];

        System.out.println("Enter attendance (1 = Present, 0 = Absent):");

        for (int i = 0; i < days; i++) {
            attendance[i] = sc.nextInt();
        }

        display(attendance);

        int present = presentCount(attendance);
        double percent = percentage(present, days);

        System.out.println("Present Days = " + present);
        System.out.println("Attendance Percentage = " + percent + "%");

        if (eligible(percent))
            System.out.println("Eligible (Attendance >=75%)");
        else
            System.out.println("Not Eligible");

        sc.close();
    }
}