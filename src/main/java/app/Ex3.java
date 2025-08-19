package app;

@FunctionalInterface
interface Adder {
    int add(int a, int b);
}

public class Ex3 {
    public static void main(String[] args) {
        Adder adder = (a,b) -> a + b; // Write the lambda here
        System.out.println(adder.add(5, 3)); // Should print 8
    }
}
