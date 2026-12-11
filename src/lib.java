import java.util.Scanner;
class library{
    int id;
    String title;
    String au;
    int price;
    library(int id,String title,String au,int price){
        this.id=id;
        this.title=title;
        this.au=au;
        this.price=price;
    }
    void display(){
        System.out.println(id+title+au+price);
    }

}
public class lib {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        library[] s=new library[n];
        for(int i=0;i<n;i++){
            int id=sc.nextInt();
            String title=sc.next();
            String au=sc.next();
            int price=sc.nextInt();
            s[i]=new library(id,title,au,price);
            
        }
        for(int i=0;i<n;i++){
            s[i].display();
        }
    }
} 
