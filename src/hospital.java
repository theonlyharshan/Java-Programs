import java.util.Scanner;
class hospital {
    public static void main(String args[]){
        Scanner bill=new Scanner(System.in);
        int cf=bill.nextInt();
        int lf=bill.nextInt();
        int pc=bill.nextInt();
        int rm=bill.nextInt();
        
        int total=cf+lf+pc+rm;

        int tax=total*8/100;
        int totals=total+tax;
        int inc=totals*25/100;

        System.out.println("the total fee is:"+totals);
        System.out.println("the TAX fee is:"+tax);
        System.out.println("the insurance is:"+inc);
    }
}
