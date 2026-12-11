import java.util.Scanner;
class StringsExample {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        String str1=sc.nextLine();
        int count=0;
        for(int i=0;i<str1.length();i++){
            if(str1.charAt(i)=='a' || str1.charAt(i)=='e'){
                char a=str1.charAt(i);
                System.out.print(Character.toUpperCase(a));
                
            }
            if(str1.charAt(i)==' '){
                count+=1;

            }
           
        }
        System.out.println(count+1);

        String str2=sc.nextLine();

        System.out.println(str1 == str2);
        System.out.println(str1.equals(str2));    


        StringBuffer sb = new StringBuffer(str1);

        sb.append(" World");

        System.out.println(sb);
        

        sb.append(" World");

        System.out.println(sb);

        String words[]=str1.split(" ");
        for(int i=0;i<count+1;i++){
            System.out.println(words[i]+"1");
        }

    }


}