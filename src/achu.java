import java.util.Scanner;
class achu {
    public static void main(String args[]){
        Scanner harshan=new Scanner(System.in);
        int a=harshan.nextInt();

        harshan.nextLine();//"this extra line is used"

        String b=harshan.nextLine();

        int l=b.length();

        System.out.println("the num: "+a);
        System.out.println("the string: "+b);
        System.out.println("the length is: "+l);

    }
}
