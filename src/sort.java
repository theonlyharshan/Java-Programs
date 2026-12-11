import java.util.Scanner;

class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        String str=sc.next();

        int[] freq=new int[26];

        for(int i=0;i<26;i++){
            freq[i]=0;
        }

        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            
            freq[ch-'a']++;

        }

        for(int i=0;i<26;i++){
            for(int j=0;j<freq[i];j++){
                if(freq[i]>0){

                    System.out.print((char)(i+'a'));
                }

            }
            
        }
    }
}