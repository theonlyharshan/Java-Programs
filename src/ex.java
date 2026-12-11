import java.util.*;

class InvalidAmountException extends Exception{
    InvalidAmountException(String msg){
        super(msg);
    }
}
class InsufficientFundsException extends Exception{
    InsufficientFundsException(String msg){
        super(msg);
    }
}

class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        try{
            double a=sc.nextDouble();
            double b=sc.nextDouble();
            double c=sc.nextDouble();

            if(b<=0){
                throw new InvalidAmountException("Error"+b+"is not valid");
            }
            else{
                a=a+b;
            }
            
            if(a<c){
                throw new InsufficientFundsException("Error: insufficient balance");
            }
            else{
                System.out.println("amount withdrawed"+c);
                a=a-c;
                System.out.println("current amount:"+a);
            }


            
            
        }
        catch (ArithmeticException e){
            System.out.println("ArithmeticException...");

        }

        catch (InvalidAmountException e){
            System.out.println(e.getMessage());
        }

        catch (InsufficientFundsException e){
            System.out.println(e.getMessage());
        }

        catch (Exception e){
            System.out.println("invalid input...");
        }

        finally{
            System.out.println("completed");
            
        }

    }
}