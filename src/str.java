import java.util.*;

class Main{
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        String[] str=sc.nextLine().split(" ");

        String s=sc.next();
        int count=0;

        for(int i=0;i<str.length;i++){
            if(s.equals(str[i])){
                count++;

            }
            

        }
        System.out.println(count);
    }
}