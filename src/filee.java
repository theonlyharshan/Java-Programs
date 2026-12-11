import java.io.*;
class fileh{
    public static void main(String[] args) throws IOException{
        File f=new File("data.txt");

        if(f.createNewFile()){
            System.out.println("File created :!!");
        }
        else{
            System.out.println("File exit :!!");
        }
        

        FileWriter fw= new FileWriter("data.txt");
        fw.write("iam harshan \n");
        fw.write("hiii hello\n");

        fw.close();

        FileReader fr= new FileReader("data.txt");
        int ch;

        while((ch=fr.read())!=-1){
            System.out.print((char)ch);
        }

        fr.close();

        if(f.delete()){
            System.out.println("file deleted");

        }

        FileReader fr1= new FileReader("data.txt");
        

        while((ch=fr1.read())!=-1){
            System.out.print((char)ch);
        }
    }
}