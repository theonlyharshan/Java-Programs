import java.util.Scanner;
class deposit {
    public static void main(String args[]){
        Scanner dop=new Scanner(System.in);
        int p=dop.nextInt();
        int r=dop.nextInt();
        int n=dop.nextInt();
        int ba=1+r/100;
        double exp=Math.pow(ba,n);
        double formula=p*exp;

        System.out.println(formula);


    }
    
}
