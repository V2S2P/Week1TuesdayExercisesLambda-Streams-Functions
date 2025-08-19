package app;

import java.util.function.Consumer;
import java.util.Arrays;
import java.util.List;

public class Ex4 {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie");

        Consumer<String> printer = name -> System.out.println(name); // Write the lambda here

        names.forEach(printer);
    }
}
