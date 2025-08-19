package app;

import java.util.List;
import java.util.stream.Collectors;

public class StreamsEx12 {
    public static void main(String[] args) {
        List<String> names = List.of("Anna", "Robert", "Christopher", "Alice", "Mark", "Jennifer");
        names.stream()
                .filter(n -> n.length() >= 5)
                .map(String::toUpperCase)
                .sorted()
                .limit(3)
                .forEach(System.out::println);
        // TODO: filter len>=5 -> map toUpperCase -> sorted -> limit(3) -> collect -> print
        // Example result: [ALICE, JENNIFER, ROBERT]
    }
}
