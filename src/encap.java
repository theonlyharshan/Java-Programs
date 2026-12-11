class student{
    private int age;

    public void setup(int a){
        age=a;
    }

    public int getup(){
        return age;
    }
}

class Main{
    public static void main(String[] args){
        student s=new student();

        s.setup(20);

        System.out.println(s.getup());
    }
}
