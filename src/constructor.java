import java.util.Scanner;
class Product{
    String name;
    int ID;
    int quan;
    int price;

    Product(int ID,String name,int quan,int price){
        this.ID=ID;
        this.name=name;
        this.quan=quan;
        this.price=price;
    }
    void display(){
        System.out.println(ID+name+quan+price);
    }
}

public class constructor {
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        Product[] s=new Product[5];
        for(int i=0;i<5;i++){
            int ID= sc.nextInt();
            sc.nextLine();
            String name=sc.nextLine();
            int quan=sc.nextInt();
            int price=sc.nextInt();
            s[i]=new Product(ID,name,quan,price);
            s[i].display();
        }
        
    }
}
