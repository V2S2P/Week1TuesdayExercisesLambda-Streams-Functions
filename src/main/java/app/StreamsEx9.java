package app;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class StreamsEx9 {
    public static void main(String[] args) {
        List<String> items = List.of("tea", "coffee", "tea", "juice", "coffee", "water");
        items.stream()
                .distinct()
                .sorted(Comparator.naturalOrder())
                .toList()
                .forEach(System.out::println);
        // TODO: distinct -> sorted (natural order) -> collect -> print
        // Expected: [coffee, juice, tea, water]
    }
}
