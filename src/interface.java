interface animal{
    void sound();

}
class dog implements animal{
    public void sound(){
        System.out.println("Dog barks");



    }
}

class Main{
    public static void main(String[] agrs){
        dog d= new dog();
        d.sound();
    }
}