import java.util.Scanner;

public class HospitalDiagnostic {

    static void display(int[][] marks) {
        System.out.println("\nDiagnostic Score Matrix:");
        for (int[] row : marks) {
            for (int value : row)
                System.out.print(value + "\t");
            System.out.println();
        }
    }

    static void patientAverage(int[][] marks) {
        System.out.println("\nAverage Score of Each Patient:");
        for (int i = 0; i < marks.length; i++) {
            int sum = 0;
            for (int j = 0; j < marks[i].length; j++)
                sum += marks[i][j];

            System.out.println("Patient " + (i + 1) + ": "
                    + (double) sum / marks[i].length);
        }
    }

    static void testAverage(int[][] marks) {
        System.out.println("\nAverage Score of Each Test:");
        for (int j = 0; j < marks[0].length; j++) {
            int sum = 0;
            for (int i = 0; i < marks.length; i++)
                sum += marks[i][j];

            System.out.println("Test " + (j + 1) + ": "
                    + (double) sum / marks.length);
        }
    }

    static int bestPatient(int[][] marks) {

        double maxAvg = 0;
        int patient = 0;

        for (int i = 0; i < marks.length; i++) {

            int sum = 0;

            for (int j = 0; j < marks[i].length; j++)
                sum += marks[i][j];

            double avg = (double) sum / marks[i].length;

            if (avg > maxAvg) {
                maxAvg = avg;
                patient = i;
            }
        }

        return patient + 1;
    }

    static int bestTest(int[][] marks) {

        double maxAvg = 0;
        int test = 0;

        for (int j = 0; j < marks[0].length; j++) {

            int sum = 0;

            for (int i = 0; i < marks.length; i++)
                sum += marks[i][j];

            double avg = (double) sum / marks.length;

            if (avg > maxAvg) {
                maxAvg = avg;
                test = j;
            }
        }

        return test + 1;
    }

    static void thresholdReport(int[][] marks, double threshold) {

        System.out.println("\nPatients Above Threshold:");

        for (int i = 0; i < marks.length; i++) {

            int sum = 0;

            for (int j = 0; j < marks[i].length; j++)
                sum += marks[i][j];

            double avg = (double) sum / marks[i].length;

            if (avg > threshold)
                System.out.println("Patient " + (i + 1));
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of patients: ");
        int p = sc.nextInt();

        System.out.print("Enter number of diagnostic tests: ");
        int t = sc.nextInt();

        int[][] marks = new int[p][t];

        System.out.println("Enter diagnostic scores:");

        for (int i = 0; i < p; i++)
            for (int j = 0; j < t; j++)
                marks[i][j] = sc.nextInt();

        display(marks);

        patientAverage(marks);
        testAverage(marks);

        System.out.println("\nBest Patient: " + bestPatient(marks));
        System.out.println("Best Test: " + bestTest(marks));

        System.out.print("Enter threshold average: ");
        double th = sc.nextDouble();

        thresholdReport(marks, th);

        sc.close();
    }
}