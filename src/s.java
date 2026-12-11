import java.util.Scanner;
class pythagorous{
    private int a;
    private int b;
    private int c;

    public pythagorous(int a, int b,int c){
        this.a=a;
        this.b=b;
        this.c=c;
    }
    public boolean calculate(){

        int a1=a*a;
        int b1=b*b;
        int c1=c*c;       
        return (a1+b1==c1 || a1+c1==b1 ||b1+c1==a1);

    }
}




class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();

        pythagorous pytho=new pythagorous(a,b,c);

        if(pytho.calculate()){
            System.out.print("they are pythagorous");
        }
        else{
            System.out.print("they are not");
        }


    }
}