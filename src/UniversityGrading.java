import java.util.Scanner;

public class UniversityGrading {

    static void studentResult(int[][] marks) {

        System.out.println("\nStudent Results:");

        for (int i = 0; i < marks.length; i++) {

            int total = 0;

            for (int j = 0; j < marks[i].length; j++)
                total += marks[i][j];

            double avg = (double) total / marks[i].length;

            char grade;

            if (avg >= 90)
                grade = 'S';
            else if (avg >= 80)
                grade = 'A';
            else if (avg >= 70)
                grade = 'B';
            else if (avg >= 60)
                grade = 'C';
            else
                grade = 'F';

            System.out.println("Student " + (i + 1)
                    + " Total=" + total
                    + " Average=" + avg
                    + " Grade=" + grade);
        }
    }

    static void topper(int[][] marks) {

        int max = 0;

        for (int i = 0; i < marks.length; i++) {

            int total = 0;

            for (int j = 0; j < marks[i].length; j++)
                total += marks[i][j];

            if (total > max)
                max = total;
        }

        System.out.println("\nTopper(s):");

        for (int i = 0; i < marks.length; i++) {

            int total = 0;

            for (int j = 0; j < marks[i].length; j++)
                total += marks[i][j];

            if (total == max)
                System.out.println("Student " + (i + 1));
        }
    }

    static void subjectAverage(int[][] marks) {

        double maxAvg = 0;
        int subject = 0;

        System.out.println("\nSubject Averages:");

        for (int j = 0; j < marks[0].length; j++) {

            int sum = 0;

            for (int i = 0; i < marks.length; i++)
                sum += marks[i][j];

            double avg = (double) sum / marks.length;

            System.out.println("Subject " + (j + 1) + ": " + avg);

            if (avg > maxAvg) {
                maxAvg = avg;
                subject = j;
            }
        }

        System.out.println("Subject with Highest Average: Subject " + (subject + 1));
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        int[][] marks = new int[n][5];

        System.out.println("Enter marks of 5 subjects:");

        for (int i = 0; i < n; i++)
            for (int j = 0; j < 5; j++)
                marks[i][j] = sc.nextInt();

        studentResult(marks);

        topper(marks);

        subjectAverage(marks);

        sc.close();
    }
}