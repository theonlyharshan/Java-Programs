import java.util.*;
class printer{
    int a,b;
    printer(int a,int b){
        this.a=a;
        this.b=b;
    }
    int num=1;

    synchronized void printout(){
        for(int i=a;i<=b;i++){
            System.out.printf("%d ",i);
            try{
                Thread.sleep(1000);
            }
            catch (InterruptedException e){
                return;

            }
        }


    }
}

class thread1 extends Thread{
    printer p;
    public thread1(printer p){
        this.p=p;
    }

    public void run(){
        p.printout();
    }
}
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        int a=sc.nextInt();
        int b=sc.nextInt();

        printer p=new printer(a,b);

        thread1 t1=new thread1(p);

        t1.start();



    }
}