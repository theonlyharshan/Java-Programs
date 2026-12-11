import java.util.*;

class Printer{
    String[] str;
    int num;
    int turn=0;
    public Printer(String[] str){
        this.str=str;
        this.num=str.length;
    }
    synchronized void printsquare(){
        int number=1;
        for(int i=0;i<=num;i+=2){
            try{
                while(turn!=0){
                    wait();
                }
                System.out.print("Thread 1"+str[i]+"\n");
                
                turn=1;
                notifyAll();

            }
            catch (InterruptedException e){
                return ;
            }
        }

    }

    synchronized void printcube(){
        int number1=65;
        for(int i=1;i<=num;i+=2){
            try{
                while(turn==0){
                    wait();
                }
                System.out.print("Thread 2"+str[i]+"\n");
                
                
                notifyAll();
            }
            catch (InterruptedException e){
                return;
            }
        }
    }

}

class square extends Thread{
    Printer p;

    square(Printer p){
        this.p=p;
    }

    public void run(){
        p.printsquare();
    }

}

class cube extends Thread{
    Printer p;

    cube(Printer p){
        this.p=p;
    }

    public void run(){
        p.printcube();
    }

}

class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        String[] str=sc.nextLine().split(" ");
        Printer p=new Printer(str);

        square t1=new square(p);
        cube t2=new cube(p);

        t1.start();
        t2.start();




    }
}