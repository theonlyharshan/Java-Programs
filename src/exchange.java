import java.util.Scanner;
class exchange {
    public static void main(String args[]){
       int num = 150;

        try {
            
            if (num > 100) {
                
                throw new IllegalArgumentException("Number is too high!");
            }

           
            System.out.println("Success! Your number is: " + num);

        } catch (IllegalArgumentException e) {
           
            System.out.println("Caught an error: " + e.getMessage());
        } catch (Exception e){

            System.out.println("there is an error");
        }

        finally{
            System.out.println("program executed");
        }
    } 
}
