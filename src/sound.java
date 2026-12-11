abstract class Animal{
    abstract void Sound();
    void display(){
        System.out.println("eats");
    }
}

class Dog extends Animal{
    void Sound(){
        System.out.println("bark");
    }
}

class cat extends Animal{
    void Sound(){
        System.out.println("meow");
    }
}

class sound{
    public static void main(String[] args){

        Dog d=new Dog();
        d.Sound();
        d.display();

        cat c=new cat();
        c.Sound();
        c.display();
    }
    
}

