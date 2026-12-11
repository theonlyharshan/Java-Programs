import java.util.Scanner;
class Employee{
    double salary;
    int workhours;

    void setbasesalary(double h){
        salary=h;

    }
}

class developer extends Employee{
    void setworkhour(int h){
        workhours=h;
    }

    void developerFinalIncome(){
        double income=salary + (salary * 0.1 * workhours / 100);
        System.out.printf("%.2f\n",income);
    }

}

class designer extends Employee{
    void setworkhour(int h){
        workhours=h;

    }
    void designerFinalIncome(){
        double income=salary + (salary * 0.05 * workhours / 100);
        System.out.printf("%.2f\n",income);

    }
}

class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        developer dp=new developer();
        dp.setbasesalary(sc.nextDouble());
        dp.setworkhour(sc.nextInt());

        designer di=new designer();
        di.setbasesalary(sc.nextDouble());
        di.setworkhour(sc.nextInt());

        dp.developerFinalIncome();
        di.designerFinalIncome();





    }
}