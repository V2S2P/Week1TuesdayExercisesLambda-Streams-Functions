package app;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Ex7 {
    public static void main(String[] args) {
        List<String> words = Arrays.asList("apple", "banana", "kiwi", "cherry");

        words.sort(Comparator.comparingInt(String::length)); // Write the lambda here

        System.out.println(words); // Should print [kiwi, apple, banana, cherry]
    }
}
