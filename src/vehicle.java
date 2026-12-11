
import java.util.Scanner;
class vehicle {
    public static void nain(String[] args){
        Scanner charge=new Scanner(System.in);
        String vehicletype=charge.nextLine();
        
        switch (vehicletype){
            case "bike":{
                int cost=20;
                int time=charge.nextInt();
                int total=time*cost;
                System.out.println("the parking charges is :"+total);
                if (time>8){
                    int t=total*10/100;
                    total=total-t;
                    System.out.println("the parking charges is :"+total);
                }
                break;
            }
            
            case "car":{
                int cost=50;
                int time=charge.nextInt();
                int total=time*cost;
                System.out.println("the parking charges is :"+total);
                if (time>8){
                    int t=total*10/100;
                    total=total-t;
                    System.out.println("the parking charges is :"+total);
                }
                break;
            }
            case "bus":{
                int cost=80;
                int time=charge.nextInt();
                int total=time*cost;
                System.out.println("the parking charges is :"+total);
                if (time>8){
                    int t=total*10/100;
                    total=total-t;
                    System.out.println("the parking charges is :"+total);
                }
                break;

            }
        }

       
        }

}
