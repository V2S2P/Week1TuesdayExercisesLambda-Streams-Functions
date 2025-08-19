package app;

import java.util.function.Predicate;

public class Ex6 {
    public static void main(String[] args) {
        Predicate<Integer> isEven = number -> number % 2 == 0; // Write the lambda here
        System.out.println(isEven.test(4)); // true
        System.out.println(isEven.test(5)); // false
    }
}
