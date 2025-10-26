package polymorphism;

public class Calculator {

    // Method Overloading
    int add(int a, int b) {
        return a + b;
    }

    double add(double a, double b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }

    public static void main(String[] args) {
        Calculator c = new Calculator();
        System.out.println(c.add(2, 3));           // Output: 5
        System.out.println(c.add(2.5, 3.5));       // Output: 6.0
        System.out.println(c.add(1, 2, 3));        // Output: 6
    }
}
