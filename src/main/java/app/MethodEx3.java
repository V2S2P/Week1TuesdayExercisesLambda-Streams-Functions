package app;

import java.util.List;
import java.util.stream.Collectors;

public class MethodEx3 {
    public static void main(String[] args) {
        List<String> words = List.of("apple", "banana", "kiwi");
        words.stream()
                .map(String::toUpperCase)
                .forEach(System.out::println);
        // TODO: map each word with String::toUpperCase
        // Expected: [APPLE, BANANA, KIWI]
    }
}
