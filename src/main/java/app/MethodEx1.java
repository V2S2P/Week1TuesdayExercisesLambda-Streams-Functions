package app;

import java.util.List;

public class MethodEx1 {
    public static void main(String[] args) {
        List<String> names = List.of("Anna", "Bob", "Alice");
        names.forEach(System.out::println);
        // TODO: print all names using System.out::println
    }
}
