import java.io.*;
import java.util.*;

class Main{
    public static void main(String[] args) throws IOException{
        Scanner sc=new Scanner(System.in);

        String header=sc.nextLine();
        //int n=sc.nextInt();
        //sc.nextLine();
        //String l=sc.next();

        //create
        File f=new File("encrypted_data.txt");
        f.createNewFile();
        //write

        FileWriter fw=new FileWriter("encrypted_data.txt");
        fw.write(header+"\n");
        fw.write("END\n");

        fw.close();

        FileReader fr=new FileReader("encrypted_data.txt");
        BufferedReader br=new BufferedReader(fr);
        String line;
        int count1=0;
        int count2=0;
        while((line=br.readLine())!=null){
            String[] values=line.split(" ");
            System.out.println(values.length);
            break;
            


            
        }

        
        
        //else{
            // System.out.println("nuetral");
        //}
        fr.close();


    }
}