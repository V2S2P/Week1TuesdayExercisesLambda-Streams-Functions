package app;

import java.util.List;

public class StreamsEx11 {
    public static void main(String[] args) {
        List<String> names = List.of("Anna", "Bob", "ALICE", "Tom");
        long count = names.stream()
                .filter(n -> n.contains("A") || n.contains("a"))
                .count();
        System.out.println(count);
        // TODO: filter names containing 'a'/'A' -> count
        // Expected: 2 (Anna, ALICE)
    }
}
