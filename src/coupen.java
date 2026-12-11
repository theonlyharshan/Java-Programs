import java.util.Scanner;
class coupen {
    public static void main(String args[]){
        Scanner cou=new Scanner(System.in);
        double coup;
        String name=cou.nextLine();
        int n_a=cou.nextInt();
        int n_c=cou.nextInt();

        int am=n_a*280;
        int cm=n_c*160;

        int tot=am+cm;

        int sc=tot*8/100;

        int gst=tot*5/100;

        int total=tot+sc+gst;

        if(total>3000){
            coup=250;
        }
        else{
            coup=0;
        }
        double totals=total-coup;

        System.out.println("the service charge is:"+sc);
        System.out.println("the gst is:"+gst);
        System.out.println("the total bill amount is:"+totals);
    }
}
