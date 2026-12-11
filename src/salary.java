
import java.util.Scanner;
class salary {
    public static void main(String args[]){
        Scanner sal=new Scanner(System.in);
        int emp_id=sal.nextInt();
        sal.nextLine();
        String name=sal.nextLine();
        
        int sl=sal.nextInt();
        
        
        int HRA=sl*20/100;
        int DA=sl*15/100;
        System.out.println(emp_id+name+sl);
        System.out.println(sl+HRA+DA);
        System.out.println(sl+HRA+DA-250);

    }
    
}
