import java.util.Scanner;
class phone{
    String brand;
    String name;
    int ram;
    int storage;
    int price;

    
    phone(String brand,String name,int ram,int storage,int price){
        this.brand=brand;
        this.name=name;
        this.ram=ram;
        this.storage=storage;
        this.price=price;
    }
    void display(){
        System.out.println("the details are:"+brand+"\n"+name+"\n"+ram+"\n"+storage+"\n"+price);
    }

}
public class smartphone{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        phone[] s=new phone[n];
        for(int i=0;i<n;i++){
            String brand=sc.next();
            String name=sc.next();
            int ram=sc.nextInt();
            int storage=sc.nextInt();
            int price=sc.nextInt();
            s[i]=new phone(brand,name,ram,storage,price);
            
        }
        for(int i=0;i<n;i++){
            s[i].display();
        }
    }
} 
