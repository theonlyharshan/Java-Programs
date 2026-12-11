import java.util.Scanner;

public class PatientTemperature {

    static void display(double[] temp) {
        System.out.println("\nPatient Temperatures:");
        for (double t : temp)
            System.out.println(t + " °C");
    }

    static double highest(double[] temp) {
        double max = temp[0];
        for (double t : temp) {
            if (t > max)
                max = t;
        }
        return max;
    }

    static double lowest(double[] temp) {
        double min = temp[0];
        for (double t : temp) {
            if (t < min)
                min = t;
        }
        return min;
    }

    static int feverCount(double[] temp) {
        int count = 0;
        for (double t : temp) {
            if (t >= 38)
                count++;
        }
        return count;
    }

    static double average(double[] temp) {
        double sum = 0;
        for (double t : temp)
            sum += t;

        return sum / temp.length;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of patients: ");
        int n = sc.nextInt();

        double[] temperature = new double[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter temperature of patient " + (i + 1) + ": ");
            temperature[i] = sc.nextDouble();
        }

        display(temperature);

        System.out.println("\nHighest Temperature = " + highest(temperature));
        System.out.println("Lowest Temperature = " + lowest(temperature));
        System.out.println("Patients with Fever = " + feverCount(temperature));
        System.out.println("Average Temperature = " + average(temperature));

        sc.close();
    }
}