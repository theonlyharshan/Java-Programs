import java.util.Scanner;
class poly{
    int pnum;
    String pname;
    int ap;
    int pt;
    int ITT;

    poly(int pnum,String pname,int ap,int pt,int ITT){
        this.pnum=pnum;
        this.pname=pname;
        this.ap=ap;
        this.pt=pt;
        this.ITT=ITT;

    }
    static int interest(int ap,int pt){
     return (ap * pt);

    }
    void display(){
        System.out.println("THE FINAL POLYCY IS:  "+ITT);
    }
}
public class policy {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        poly[] s=new poly[n];
        for(int i=0;i<n;i++){
            int pnum=sc.nextInt();
            String pname=sc.next();
            int ap=sc.nextInt();
            int pt=sc.nextInt();
            int ITT=poly.interest(ap,pt);
            s[i]=new poly(pnum,pname,ap,pt,ITT);
            s[i].display();

        }
    }
}
