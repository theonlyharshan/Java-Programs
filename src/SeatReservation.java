import java.util.Scanner;

public class SeatReservation {

    static void displaySeats(int[][] seats) {
        System.out.println("\nSeat Layout");
        for (int[] row : seats) {
            for (int seat : row)
                System.out.print(seat + " ");
            System.out.println();
        }
    }

    static boolean available(int[][] seats, int row, int col) {
        return seats[row][col] == 0;
    }

    static void reserveSeat(int[][] seats, int row, int col) {
        seats[row][col] = 1;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter rows: ");
        int r = sc.nextInt();

        System.out.print("Enter columns: ");
        int c = sc.nextInt();

        int[][] seats = new int[r][c];

        displaySeats(seats);

        System.out.print("Enter row number (0-" + (r - 1) + "): ");
        int row = sc.nextInt();

        System.out.print("Enter column number (0-" + (c - 1) + "): ");
        int col = sc.nextInt();

        if (available(seats, row, col)) {
            reserveSeat(seats, row, col);
            System.out.println("Seat Reserved Successfully.");
        } else {
            System.out.println("Seat Already Reserved.");
        }

        displaySeats(seats);

        sc.close();
    }
}