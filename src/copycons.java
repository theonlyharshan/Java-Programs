import java.util.Scanner;
class Student{
    int rollno;
    String name;
    Student(int rollno,String name){
        this.rollno=rollno;
        this.name=name;
        System.out.println(rollno+name);
    }
    Student(Student s){
        this.rollno=s.rollno;
        System.out.println("HI "+rollno);

    }

}
public class copycons {
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        Student[] s=new Student[2];
        for(int i=0;i<2;i++){
            int rollno=sc.nextInt();
            String name=sc.next();
            s[i]=new Student(rollno,name);
        }

        Student[] lib=new Student[2];
        for(int i=0;i<2;i++){
            lib[i]=new Student(s[i]);
        }

    }
}
