import java.util.Scanner;

class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a=0;
        int b=1;
        int c=0;
        if(n>2){
            for(int i=2;i<=n;i++){
                c=a+b;
                a=b;
                b=c;
            }
            System.out.printf("%d\n",c);


        }
        if(c%2==0){
            System.out.printf("even\t");
        }
        else{
            System.out.printf("odd\t");
        }
        int sum=0;

        while(c>0){
            int num=(int)(c%10);
            sum+=num;
            c=c/10;


        }
        System.out.printf("%d",sum);



        
    }
}