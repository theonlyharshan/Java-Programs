import java.util.*;

class invalid extends Exception{
    public invalid(String msg){
        super(msg);
    }
}
class inalnum extends Exception{
    public inalnum(String msg){
        super(msg);
    }
}
class inspe extends Exception{
    public inspe(String msg){
        super(msg);
    }
}

class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int count1=0;
        int count2=0;
        int count3=0;



        

        try{
            String str=sc.next();

            for(int i=0;i<str.length();i++){
                char ch=str.charAt(i);

                if(Character.isLetter(ch)){
                  count1+=1;

                }
                else if(Character.isDigit(ch)){
                   count2+=1;
                }
                else{
                 count3+=1;
                }


            }
            if (str.length()!=10){
                throw new invalid("not in the length");

            }
            else if(count1==0 || count2==0){
                throw new inalnum("should contain al num");
            }
            else if(count3!=0){
                throw new inspe("should not contain special charector");
            }
            else{
                System.out.printf("Coupon code applied successfully!");
            }
        }

        catch (invalid e){
            System.out.printf(e.getMessage());
        }
        catch (inalnum e){
            System.out.printf(e.getMessage());
        }
        catch (inspe e){
            System.out.printf(e.getMessage());
        }
    }
}