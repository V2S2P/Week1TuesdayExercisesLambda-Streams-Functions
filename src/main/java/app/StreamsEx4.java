package app;

import java.util.List;

public class StreamsEx4 {
    public static void main(String[] args) {
        List<String> names = List.of("Anna", "Bob", "Alice", "Mark", "Amy");
        names.stream()
                .filter(n -> n.contains("A") || n.contains("a"))
                .forEach(System.out::println);
        // TODO: filter names starting with "A" -> forEach print
        // Expected: Anna, Alice, Amy
    }
}
