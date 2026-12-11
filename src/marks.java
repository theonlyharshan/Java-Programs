import java.util.Scanner;
class marks {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        int n=sc.nextInt();
        int[] arr=new int[n];

        for (int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }

        for(int i=0;i<n;i++){
            System.out.println(arr[i]);
        }
        int max=arr[0];
        for(int i=0;i<n;i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }
        System.out.println("the max element is:"+max);

        int min=arr[0];
        for(int i=0;i<n;i++){
            if(arr[i]<min){
                min=arr[i];
            }
        }

        System.out.println("the min element is:"+min);

        int avg=0;

        for(int i=0;i<n;i++){
            avg+=arr[i];
        }
        int avgs=avg/n;
        System.out.println("the avg value is:"+avgs);
        System.out.println("the marks that are above the avg value of the class are:");
        for(int i=0;i<n;i++){
            if(arr[i]>avgs){
                System.out.println(arr[i]);
            }
        }
    }
}
