import java.util.*;

class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        String[] str=sc.nextLine().split(" ");

        for(int i=0;i<str.length;i++){
            int n=str[i].length();
            System.out.println(n);
        }
    }
}
