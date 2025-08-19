package app;

import java.util.List;
import java.util.stream.Collectors;

public class StreamsEx6 {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);
        numbers.stream()
                .filter(n -> n % 2 == 0)
                .map(n -> n * 2)
                .forEach(n -> System.out.println(n));
        // TODO: filter even -> map n*2 -> collect -> print
        // Expected: [4, 8, 12]
    }
}
