import java.util.Scanner;

public class PatternMenu {

    public static void left(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++)
                System.out.print("*");
            System.out.println();
        }
    }

    public static void right(int n) {
        for (int i = 1; i <= n; i++) {

            for (int j = 1; j <= n - i; j++)
                System.out.print(" ");

            for (int j = 1; j <= i; j++)
                System.out.print("*");

            System.out.println();
        }
    }

    public static void pyramid(int n) {
        for (int i = 1; i <= n; i++) {

            for (int j = 1; j <= n - i; j++)
                System.out.print(" ");

            for (int j = 1; j <= 2 * i - 1; j++)
                System.out.print("*");

            System.out.println();
        }
    }

    public static void rectangle(int n) {
        for (int i = 1; i <= n; i++) {

            for (int j = 1; j <= n; j++) {

                if (i == 1 || i == n || j == 1 || j == n)
                    System.out.print("*");
                else
                    System.out.print(" ");

            }

            System.out.println();
        }
    }

    public static void diamond(int n) {

        for (int i = 1; i <= n; i++) {

            for (int j = 1; j <= n - i; j++)
                System.out.print(" ");

            for (int j = 1; j <= 2 * i - 1; j++)
                System.out.print("*");

            System.out.println();
        }

        for (int i = n - 1; i >= 1; i--) {

            for (int j = 1; j <= n - i; j++)
                System.out.print(" ");

            for (int j = 1; j <= 2 * i - 1; j++)
                System.out.print("*");

            System.out.println();
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice;

        do {

            System.out.println("\n1.Left");
            System.out.println("2.Right");
            System.out.println("3.Pyramid");
            System.out.println("4.Hollow Rectangle");
            System.out.println("5.Diamond");
            System.out.println("6.Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            if (choice != 6) {
                System.out.print("Enter size: ");
                int n = sc.nextInt();

                switch (choice) {
                    case 1:
                        left(n);
                        break;
                    case 2:
                        right(n);
                        break;
                    case 3:
                        pyramid(n);
                        break;
                    case 4:
                        rectangle(n);
                        break;
                    case 5:
                        diamond(n);
                        break;
                    case 6:
                        break;
                    default:
                        System.out.println("Invalid Choice");
                }
            }

        } while (choice != 6);

        System.out.println("Program Ended");
    }
}