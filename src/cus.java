import java.util.Scanner;
class Customer{
    public int calculate(int a){
        return a/10;
    }

}
class prime extends Customer{
    public int calculate(int a){
        return 2*(a/10);
    }
}
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        String y=sc.next().toLowerCase();
        Customer c;
        if(y.equals("yes")){
            c=new prime();
            

        }
        else{
            c=new Customer();
        }

        int points=c.calculate(a);
        System.out.printf("%d",points);
    }
}