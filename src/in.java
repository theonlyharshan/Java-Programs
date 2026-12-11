import java.util.Scanner;

class Animal{
    void eating(){
        System.out.printf("Animal is eating\n");
    }
}

class bird extends Animal{
    void eating(){
        System.out.printf("birds eating\n");
    }
    void fly(){
        System.out.printf("birds flyy..\n");
    }
}
class mammal extends Animal{
    void eating(){
        System.out.printf("mammal is eating\n");
    }
    void run(){
        System.out.printf("mammal runss..\n");
    }

}

class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        if(num==1){
            bird b=new bird();
            b.eating();
            b.fly();
        }
        else if(num==2){
            mammal m=new mammal();
            m.eating();
            m.run();
        }
        else{
            System.out.printf("invalid input..!\n");
        }

    }
}