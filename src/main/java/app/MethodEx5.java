package app;

import java.util.Arrays;
import java.util.List;

public class MethodEx5 {
    public static void main(String[] args) {
        List<String> words = Arrays.asList("pear", "apple", "banana");
        words.stream()
                .sorted(String::compareToIgnoreCase)
                .forEach(System.out::println);
        // TODO: sort using String::compareToIgnoreCase
        // Expected: [apple, banana, pear]
    }
}
