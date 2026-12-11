import java.util.Scanner;
class parallel{
    double u1;
    double u2;

    public parallel(double u1, double u2){
        this.u1=u1;
        this.u2=u2;
    }

    public double calculate(){
        double s=(Math.sqrt(u1*u2))*0.1;
        System.out.printf("%.2f\n",s);
        System.out.printf("%.2f\n",u1-s);
        System.out.printf("%.2f\n",u2+s);
        return 0;

    }



}
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        double u1=sc.nextDouble();
        double u2=sc.nextDouble();

        parallel p=new parallel(u1,u2);

        p.calculate();





    }
}