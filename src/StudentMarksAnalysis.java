import java.util.Scanner;

public class StudentMarksAnalysis {

    static void displayMarks(int[] marks) {
        System.out.println("\nStudent Marks:");
        for (int i = 0; i < marks.length; i++) {
            System.out.println("Student " + (i + 1) + ": " + marks[i]);
        }
    }

    static int highestMark(int[] marks) {
        int max = marks[0];
        for (int i = 1; i < marks.length; i++) {
            if (marks[i] > max)
                max = marks[i];
        }
        return max;
    }

    static int lowestMark(int[] marks) {
        int min = marks[0];
        for (int i = 1; i < marks.length; i++) {
            if (marks[i] < min)
                min = marks[i];
        }
        return min;
    }

    static double average(int[] marks) {
        int sum = 0;
        for (int mark : marks)
            sum += mark;
        return (double) sum / marks.length;
    }

    static int aboveAverage(int[] marks, double avg) {
        int count = 0;
        for (int mark : marks) {
            if (mark > avg)
                count++;
        }
        return count;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        int[] marks = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter mark of student " + (i + 1) + ": ");
            marks[i] = sc.nextInt();
        }

        displayMarks(marks);

        double avg = average(marks);

        System.out.println("\nHighest Mark = " + highestMark(marks));
        System.out.println("Lowest Mark = " + lowestMark(marks));
        System.out.println("Average = " + avg);
        System.out.println("Students Above Average = " + aboveAverage(marks, avg));

        sc.close();
    }
}