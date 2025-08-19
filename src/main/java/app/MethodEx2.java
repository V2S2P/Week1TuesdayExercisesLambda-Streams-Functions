package app;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class MethodEx2 {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4);

        String hexStrings = numbers.stream()
                .map(Integer::toHexString)
                .map(s -> "\"" + s + "\"")
                .collect(Collectors.joining(",","[","]"));

        System.out.println(hexStrings);
        // TODO: use map and Integer::toHexString to convert to hex
        // Expected: [1, 2, 3, 4] -> ["1", "2", "3", "4"]
    }
}
