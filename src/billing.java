import java.util.Scanner;
class billing {
    public static void main(String args[]){
        Scanner price=new Scanner(System.in);
        int amt=price.nextInt();
        price.nextLine();
        System.out.print(amt+amt*5/100);
    }
    
}
