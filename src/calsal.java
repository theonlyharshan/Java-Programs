abstract class Employee{
    String name;
    int sal;
    Employee(String name,int sal){
        this.name=name;
        this.sal=sal;
    }
    abstract int calculate();

}

class hr extends Employee{
    hr(String name,int sal){
        super(sal);
    }
    int calculate(){
        return sal+1000;
    }
}

class ad extends Employee{
    ad(String name,int sal){
        super(sal);
    }
    int calculate(){
        return sal+2000;
    }
}

class calsal{
    public static void main(String[] args){
        Employee e;
        e=new hr("ha",100);

    }
}