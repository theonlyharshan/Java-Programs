import java.util.Scanner;

abstract class Geometry{
    abstract  double calculateArea();
    abstract  double calculatePerimeter();
}

class rect extends Geometry{
    double length;
    double breath;
    public rect(double length, double breath){
        this.length=length;
        this.breath=breath;
    }

    double calculateArea(){
        return length*breath;

    }
    double calculatePerimeter(){
        return 2*(length+breath);
    }



}

class sq extends Geometry{
    double s;
    public sq(double s){
        this.s=s;
    }
    double calculateArea(){
        return s*s;
    }

    double calculatePerimeter(){
        return 4*s;
    }


}


class cir extends Geometry{
    double r;
    public cir(double r){
        this.r=r;
    }

    double calculateArea(){
        return 3.14*r*r;
    }

    double calculatePerimeter(){
        return 2*3.14*r;
    }

}

class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        double l=sc.nextDouble();
        double b=sc.nextDouble();
        double s=sc.nextDouble();
        double r=sc.nextDouble();

        Geometry re=new rect(l,b);
        Geometry sqr=new sq(s);
        Geometry c=new cir(r);


        System.out.printf("%.2f\n",re.calculateArea());
        System.out.printf("%.2f\n",re.calculatePerimeter());       
        System.out.printf("%.2f\n",sqr.calculatePerimeter());
        System.out.printf("%.2f\n",sqr.calculatePerimeter());      
        System.out.printf("%.2f\n",c.calculateArea());
        System.out.printf("%.2f\n",c.calculateArea());     


    }
}