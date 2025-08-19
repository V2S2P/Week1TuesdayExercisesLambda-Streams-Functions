package app;

import java.util.List;
import java.util.stream.Collectors;

class Person {
    String name;
    Person(String name) { this.name = name; }
    public String toString() { return name; }
}

public class MethodEx4 {
    public static void main(String[] args) {
        List<String> names = List.of("Alice", "Bob");
        names.stream()
                .map(Person::new)
                .forEach(System.out::println);
        // TODO: map each name to new Person(name) using Person::new
        // Expected: [Alice, Bob]
    }
}
