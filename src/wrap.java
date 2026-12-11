import java.util.ArrayList;

class wrapped{
    public static void main(String[] args){
        ArrayList<Integer> numbers = new ArrayList<>();

        numbers.add(10);
        numbers.add(20);

        for(int i=0;i<2;i++){
            System.out.println(numbers.get(i));
        }

    }


}