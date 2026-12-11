import java.util.Scanner;

public class BankTransaction {

    static void display(int[] arr) {
        System.out.println("\nTransactions:");
        for (int x : arr)
            System.out.print(x + " ");
        System.out.println();
    }

    static int totalCredits(int[] arr) {
        int sum = 0;
        for (int x : arr)
            if (x > 0)
                sum += x;
        return sum;
    }

    static int totalDebits(int[] arr) {
        int sum = 0;
        for (int x : arr)
            if (x < 0)
                sum += x;
        return sum;
    }

    static int highest(int[] arr) {
        int max = arr[0];
        for (int x : arr)
            if (x > max)
                max = x;
        return max;
    }

    static int lowest(int[] arr) {
        int min = arr[0];
        for (int x : arr)
            if (x < min)
                min = x;
        return min;
    }

    static int search(int[] arr, int key) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key)
                return i;
        }
        return -1;
    }

    static void sort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of transactions: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter transaction amounts:");
        for (int i = 0; i < n; i++)
            arr[i] = sc.nextInt();

        display(arr);

        System.out.println("Total Credits = " + totalCredits(arr));
        System.out.println("Total Debits = " + totalDebits(arr));
        System.out.println("Highest Transaction = " + highest(arr));
        System.out.println("Lowest Transaction = " + lowest(arr));

        System.out.print("Enter transaction to search: ");
        int key = sc.nextInt();

        int pos = search(arr, key);

        if (pos != -1)
            System.out.println("Transaction found at position " + (pos + 1));
        else
            System.out.println("Transaction not found.");

        sort(arr);

        System.out.println("Transactions after Sorting:");
        display(arr);

        sc.close();
    }
}