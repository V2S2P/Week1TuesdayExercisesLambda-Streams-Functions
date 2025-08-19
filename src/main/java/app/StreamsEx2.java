package app;

import java.util.List;

public class StreamsEx2 {
    public static void main(String[] args) {
        List<String> names = List.of("Anna", "Bob", "Alice", "Mark");
        names.stream()
                .map(n -> n.toUpperCase())
                .forEach(n -> System.out.println(n));
        // TODO: stream -> map toUpperCase -> forEach print
        // Expected: ANNA, BOB, ALICE, MARK (each on its own line)
    }
}
