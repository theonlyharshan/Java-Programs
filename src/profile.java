import java.util.Scanner;
class profiles{
    int reg;
    String name;
    String dep;
    int year;
    profiles(int reg,String name,String dep,int year){
        this.reg=reg;
        this.name=name;
        this.dep=dep;
        this.year=year;
    }
    void display(){
        System.out.println(reg+name+dep+year);
    }

}
public class profile {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        profiles[] s=new profiles[n];
        for(int i=0;i<n;i++){
            int reg=sc.nextInt();
            String name=sc.next();
            String dep=sc.next();
            int year=sc.nextInt();
            s[i]=new profiles(reg,name,dep,year);
            
        }
        for(int i=0;i<n;i++){
            s[i].display();
        }
    }
} 
