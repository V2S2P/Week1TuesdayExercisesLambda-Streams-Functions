package app;

@FunctionalInterface
interface Printer {
    void print(String message);
}

public class Ex2 {
    public static void main(String[] args) {
        Printer printer = msg -> System.out.println(msg); // Write the lambda here
        printer.print("hello");
    }
}
