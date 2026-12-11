

class Calculator {

    // Method 1
    void add(int a, int b) {
        System.out.println(a + b);
    }

    // Method 2
    void add(int a, int b, int c) {
        System.out.println(a + b + c);
    }

    // Method 3
    void add(double a, double b) {
        System.out.println(a + b);
    }
}

class Main {
    public static void main(String[] args) {

        Calculator c = new Calculator();

        c.add(10, 20);

        c.add(10, 20, 30);

        c.add(10.5, 20.5);
    }
}