import java.util.Scanner;

class Vehicle{
    double distance;
    double time;
    public Vehicle(double distance,double time){
        this.distance=distance;
        this.time=time;
    }
}
class car extends Vehicle{

    public car(double distance,double time){
        super(distance,time);
    }
    double speed;
    String d;
    void calc(){
        speed=distance/time;
        if(speed<20.0){
            d="slow";

        }
        else if(speed>=20 && speed<=60){
            d="avg";
        }
        else if(speed>60){
            d="fast";
        }
    }

    void display(){
        System.out.printf("brand : Toyota\n");
        System.out.printf("%.2f %s\n",speed,d);


    }

    void pd(double newtime){
        distance=speed*newtime;
        System.out.printf("%.2f",distance);

    }

    void pt(double newdis){
        time=newdis/speed;
        System.out.printf("%.2f",time);
    }
}
class Main{
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        double distance=sc.nextDouble();
        double time=sc.nextDouble();

        

        car c=new car(distance,time);//must from chile to parent
        
        double newtime=sc.nextDouble();
        double newdistance=sc.nextDouble();
        c.calc();
        c.display();
        c.pd(newtime);
        c.pt(newdistance);

        




    }
}