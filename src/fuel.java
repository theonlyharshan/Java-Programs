import java.util.Scanner;
class fuel {
    public static void main(String args[]){
        Scanner petrol=new Scanner(System.in);
        int dis=petrol.nextInt();
        petrol.nextLine();
        int mil=petrol.nextInt();
        petrol.nextLine();
        int lit=petrol.nextInt();
        petrol.nextLine();
        int d=dis/mil;
        System.out.println("the total lit of petrol is:"+dis/mil);
        System.out.println("the total amt is:"+d*lit);
    }
}
