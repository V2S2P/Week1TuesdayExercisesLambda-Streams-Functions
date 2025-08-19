package app;

import java.util.List;
import java.util.stream.Collectors;

public class StreamsEx7 {
    public static void main(String[] args) {
        List<String> words = List.of("a", "map", "stream", "java", "lambda");
        words.stream()
                .filter(n -> n.length() > 3)
                .map(String::toUpperCase)
                .toList()
                .forEach(System.out::println);
        // TODO: filter length > 3 -> map toUpperCase -> collect -> print
        // Example result: [STREAM, JAVA, LAMBDA]
    }
}
