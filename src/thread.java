import java.util.Scanner;
class calculation{
    int n;
    int turn=1;
    calculation(int n){
        this.n=n;
    }

    synchronized void square(int i){
        try{
            while(turn!=1)
                wait();
            System.out.println("square:"+(i*i));

            turn=2;
            notifyAll();
        }
        catch (InterruptedException e){
            System.out.println(e);

        }
    }
    synchronized void cube(int i){
        try{
            while(turn!=2)
                wait();

            System.out.println("cube"+(i*i*i));

            turn=1;
            notifyAll();
        }

        catch (InterruptedException e){
            System.out.println(e);
        }
    }


}

class squaretask extends Thread{
    calculation c;

    squaretask(calculation c){
        this.c=c;
    }
    public void run(){
        for(int i=1;i<=c.n;i+=2){
            c.square(i);
        }
    }
}


class cubetask extends Thread{
    calculation c;
    cubetask(calculation c){
        this.c=c;
    }

    public void run(){
        for(int i=1;i<=c.n;i+=2){
            c.cube(i);
        }
    }
}
class Main{
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);

        int n=sc.nextInt();

        calculation c= new calculation(n);

        squaretask s_t=new squaretask(c);
        cubetask c_t=new cubetask(c);

        s_t.start();
        c_t.start();


    }
}