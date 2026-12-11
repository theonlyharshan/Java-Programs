import java.util.Scanner;
abstract class curency{
    abstract double convert(double amount);
}

class convert1 extends curency{
    double convert(double r1){
        return r1*0.84;
    }
}

class convert2 extends curency{
    double convert(double r2){
        return r2*1.19;
    }
}
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        double r1=sc.nextDouble();
        double r2=sc.nextDouble();

        covert1 c=new convert1();
        convert2 c1=new convert2();

        System.out.printf("%.2f\n",c.convert(r1));
        System.out.printf("%.2f",c1.convert(r2));


    }
}