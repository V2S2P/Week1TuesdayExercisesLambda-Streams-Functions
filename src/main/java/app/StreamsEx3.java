package app;

import java.util.List;
import java.util.stream.Collectors;

public class StreamsEx3 {
    public static void main(String[] args) {
        List<String> names = List.of("Kiwi", "Banana", "Pear");
        List<Integer> length = names.stream()
                .map(n -> n.length())
                .collect(Collectors.toList());
        System.out.println(length);
        // TODO: List<Integer> lengths = names.stream()....collect(Collectors.toList());
        // Example result: [4, 6, 4]
    }
}
