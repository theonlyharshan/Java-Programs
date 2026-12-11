import java.util.Scanner;
class price{

    int cost;

}
class discount extends price{
    private double d_rate;
    public discount(int c, double d){
        this.cost=c;
        this.d_rate=d;
    }

    public double display(){
        return cost*(1-d_rate);

    }


}

class Main{
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        int c=sc.nextInt();
        double d=sc.nextDouble();

        discount dis= new discount(c,d);

        double redult=dis.display();

        System.out.printf("the discount price is %.2f", redult);


    }
}