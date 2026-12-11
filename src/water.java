import java.util.Scanner;

class water {
    public static void main(String args[]){
        
        Scanner ho=new Scanner(System.in);

        int n=0;
        int count=0;
        while (n<7) {
            int num=ho.nextInt();
            count+=num;
            n+=1;
        }

        System.out.println("the avg num of glases taken per day is:"+count/7);
        if(count/7>=8){
            System.out.println("the avg daily intake satisfies the recommended value");

        }
        else{
            System.out.println("the avg daily intake not satisfies the recommended value");

        }

    }
}
