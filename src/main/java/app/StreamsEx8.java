package app;

import java.util.List;
import java.util.Comparator;
import java.util.stream.Collectors;

public class StreamsEx8 {
    public static void main(String[] args) {
        List<String> words = List.of("apple", "banana", "kiwi", "cherry");
        words.stream()
                .sorted(Comparator.comparing(String::length))
                .toList()
                .forEach(System.out::println);
        // TODO: words.stream().sorted( ... ).collect(toList()) -> print
        // Expected: [kiwi, apple, banana, cherry]
    }
}
