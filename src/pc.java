import java.util.Scanner;
class student{
    double calculate(double a,double b){
        double per=(b/a)*100;
        return per;
    }

}
class scholar extends student{
    double calculate(double a,double b){


        double per=(b/a*100)+5.00;
        return per;
       // return super.calculate(a,b)+5;


    }

}
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        double a=sc.nextDouble();
        double b=sc.nextDouble();

        student s=new student();
        scholar scc=new scholar();

        System.out.printf("%.2f\n",s.calculate(a,b));
        System.out.printf("%.2f\n",scc.calculate(a,b));







        
    }
}