
import java.util.Scanner;
class atm {
    public static void main(String args[]){
        Scanner pin_num=new Scanner(System.in);
        int n=0;
        int pin=1234;
        while (n<3) {
            int num=pin_num.nextInt();
            n=n+1;
            if(num==pin){
                System.out.println("the entered pin num is valid");
                break;
            }
            else{
                System.out.println("the pin entered id not matching, try again");
            }

        }
        if (n>2){
            System.out.println("card blocked");
        }
    }
}
