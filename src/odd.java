import java.util.Scanner;

class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int[] od=new int[5];
        int[] ev=new int[5];
        int a=0;
        int b=0;
        for(int i=0;i<n;i++){
            if(arr[i]%2!=0){
                od[a]=arr[i];
                a++;


            }
            else{
                ev[b]=arr[i];
                b++;
            }
        }

        System.out.printf("the odd elements:\n");
        for(int i=0;i<a;i++){
            System.out.printf("%d",od[i]);
        }
        System.out.printf("the even elements\n");
        for(int i=0;i<b;i++){
            System.out.printf("%d",ev[i]);
        }




        
    }

    
}