import java.util.Scanner;

public class SupermarketSales {

    static void display(int[][] sales) {
        System.out.println("\nSales Matrix:");
        for (int[] row : sales) {
            for (int value : row)
                System.out.print(value + "\t");
            System.out.println();
        }
    }

    static void categoryTotal(int[][] sales) {
        System.out.println("\nWeekly Sales of Each Category:");
        for (int i = 0; i < sales.length; i++) {
            int sum = 0;
            for (int j = 0; j < sales[i].length; j++)
                sum += sales[i][j];
            System.out.println("Category " + (i + 1) + ": ₹" + sum);
        }
    }

    static void dayTotal(int[][] sales) {
        System.out.println("\nTotal Sales for Each Day:");
        for (int j = 0; j < sales[0].length; j++) {
            int sum = 0;
            for (int i = 0; i < sales.length; i++)
                sum += sales[i][j];
            System.out.println("Day " + (j + 1) + ": ₹" + sum);
        }
    }

    static int bestCategory(int[][] sales) {
        int max = 0, index = 0;
        for (int i = 0; i < sales.length; i++) {
            int sum = 0;
            for (int j = 0; j < sales[i].length; j++)
                sum += sales[i][j];
            if (sum > max) {
                max = sum;
                index = i;
            }
        }
        return index + 1;
    }

    static int bestDay(int[][] sales) {
        int max = 0, index = 0;
        for (int j = 0; j < sales[0].length; j++) {
            int sum = 0;
            for (int i = 0; i < sales.length; i++)
                sum += sales[i][j];
            if (sum > max) {
                max = sum;
                index = j;
            }
        }
        return index + 1;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of product categories: ");
        int r = sc.nextInt();

        System.out.print("Enter number of days: ");
        int c = sc.nextInt();

        int[][] sales = new int[r][c];

        System.out.println("Enter sales:");

        for (int i = 0; i < r; i++)
            for (int j = 0; j < c; j++)
                sales[i][j] = sc.nextInt();

        display(sales);
        categoryTotal(sales);
        dayTotal(sales);

        System.out.println("\nBest Selling Category: " + bestCategory(sales));
        System.out.println("Highest Sales Day: Day " + bestDay(sales));

        sc.close();
    }
}