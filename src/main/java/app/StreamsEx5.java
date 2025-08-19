package app;

import java.util.List;

public class StreamsEx5 {
    public static void main(String[] args) {
        List<String> names = List.of("Tom", "Jenny", "Lia", "Chris", "Bo");
        names.stream()
                .filter(n -> n.length() <= 4)
                .forEach(n -> System.out.println(n));
        // TODO: filter names length <= 4 -> collect to List -> print the list
        // Example result: [Tom, Lia, Bo]
    }
}
