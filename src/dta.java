import java.io.FileReader;


public class dta {
    public static void main(String[] args){
        try{
            FileReader f= new FileReader("data.txt");
            System.out.println("file not found");
        }
        catch(Exception e){
            System.out.println("file not found");


        }
    }

    
}
