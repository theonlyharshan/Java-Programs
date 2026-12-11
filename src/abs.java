import java.util.Scanner;
abstract class parent{
    public parent(){
        System.out.println("calculator iniii..");
    }
    abstract int add(int a,int b);
    abstract int mul(int a,int b);
}
class child extends parent{
    public child(){
        super();
        System.out.println("sub calc iniii....");

    }

    int add(int a, int b){
        return a+b;
    }
    int mul(int b, int a){
        return a*b;
    }

    public void process(){
        Scanner sc=new Scanner(System.in);

        int a=sc.nextInt();
        int b=sc.nextInt();

        add(a,b);
        mul(a,b);
    }





}
class Main{
    public static void main(String[] args){
        new child().process();
        
    }
}