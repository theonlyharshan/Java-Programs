import java.util.*;
class Main{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        String[] str=sc.next().split("");

        int low=0;
        int high=str.length-1;
        int count=0;

        for(int i=0;i<high/2;i++){
            if(str[low].equals(str[high])){
                count+=1;
            }
        }
        if(count==high/2){
            System.out.println("pallindrome");
        }
        else{
            System.out.println("not pallindrome");
        }

    }
}