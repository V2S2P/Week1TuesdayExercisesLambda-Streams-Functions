package app;

import java.util.List;

public class StreamsEx1 {
    public static void main(String[] args) {
        List<String> names = List.of("Anna", "Bob", "Alice", "Mark");
        names.forEach(System.out::println);
        // TODO: print each name using stream + forEach
    }
}
