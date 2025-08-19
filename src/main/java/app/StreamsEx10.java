package app;

import java.util.List;

public class StreamsEx10 {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5);
        int numSquared = numbers.stream()
                .mapToInt(n -> n * n)
                .sum();
        System.out.println(numSquared);
        // TODO: numbers.stream().mapToInt(n -> n * n).sum()
        // Expected: 55
    }
}
