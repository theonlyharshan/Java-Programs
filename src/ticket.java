import java.util.Scanner;
class ticket {
    public static void main(String args[]){
        Scanner price=new Scanner(System.in);
        String name=price.nextLine();
        int tp=price.nextInt();

        if (tp<12){
            System.out.println("the ticket price is:"+120);
        }
        else if(tp>12 && tp<59){
            System.out.println("the ticket price is:"+200);
        }
        else if(tp>59 ){
            System.out.println("the ticket price is:"+150);
        }
    }

    
}
