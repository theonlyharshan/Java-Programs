import java.util.Scanner;

public class Organization {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] level = {"CEO", "MGR", "LEAD", "DEV", "EMP"};

        System.out.print("Enter levels: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {

            for (int j = 0; j <= i; j++) {
                if (i < level.length)
                    System.out.print(level[i] + " ");
                else
                    System.out.print("EMP ");
            }

            System.out.println();
        }
    }
}