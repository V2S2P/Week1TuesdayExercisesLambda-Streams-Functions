package app;

import java.util.function.Function;

public class Ex5 {
    public static void main(String[] args) {
        Function<Integer, Integer> doubler = total -> total * 2; // Write the lambda here
        System.out.println(doubler.apply(5)); // Should print 10
    }
}
