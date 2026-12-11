class student{
    private String name;
    private int age;
    void setdata(String name,int age){
        this.name=name;
        this.age=age;
    }
    int getdata(){
        return age;

    }
}

class encapsulation
{
    public static void main(String[] args){
        student s=new student();
        s.setdata("harshan",19);
        int a=s.getdata();
        System.out.println(a);
    }
}