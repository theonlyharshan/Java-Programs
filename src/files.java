
import java.io.*;
import java.util.*;

class Main {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);

        // Getting input
        String header = sc.nextLine();

        int n = sc.nextInt();
        sc.nextLine();

        String[] row = new String[n];

        for (int i = 0; i < n; i++) {
            row[i] = sc.nextLine();
        }

        // Creating file
        File f = new File("Table.txt");
        f.createNewFile();

        // Writing in file
        FileWriter fw = new FileWriter("Table.txt");

        fw.write(header + "\n");

        for (int i = 0; i < n; i++) {
            fw.write(row[i] + "\n");
        }

        fw.close();

        // Reading from file
        FileReader fr = new FileReader("Table.txt");
        BufferedReader br = new BufferedReader(fr);

        String line;

        while ((line = br.readLine()) != null) {
            String[] values = line.split(",");

            for (int i = 0; i < values.length; i++) {
                System.out.printf("%-8s", values[i]);
            }

            System.out.println();
        }

        br.close();
        sc.close();
    }
}
