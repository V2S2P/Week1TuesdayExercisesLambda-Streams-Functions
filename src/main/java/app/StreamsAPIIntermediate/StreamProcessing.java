package app.StreamsAPIIntermediate;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StreamProcessing {
    public static void main(String[] args) {
        // Create a list of books
        List<Book> books = List.of(new Book("Game Of Thrones", "GRR", 2004, 9.2, 780),
                new Book("Harry Potter", "Rowling", 2005, 8.6, 560),
                new Book("Star Wars", "Valdemar", 1982, 8.5, 890),
                new Book("Shit", "Valdemar", 1999, 2.8, 200));
        // Calculate the average rating of all books
        System.out.println("\n");
            books.stream()
                    .mapToDouble(Book::getRating)
                    .average()
                    .ifPresent(System.out::println);
        // Filter and display books published after a specific year
        System.out.println("\n");
        int year = 1983;
            books.stream()
                    .filter(b -> b.getPublicationYear() > year)
                    .forEach(b -> System.out.println(b.getTitle()));
        // Sort books by rating in descending order
        System.out.println("\n");
            books.stream()
                    .sorted(Comparator.comparing(Book::getRating).reversed())
                    .forEach(b -> System.out.println(b.getTitle() + "- " + b.getRating()));
        // Find and display the title of the highest-rated book
        System.out.println("\n");
            books.stream()
                    .max(Comparator.comparing(Book::getRating))
                    .map(Book::getTitle)
                    .ifPresent(System.out::println);
        // Group books by author and calculate average rating for each author
        System.out.println("\n");
            Map<String,Double> authorAverage = books.stream()
                    .collect(Collectors.groupingBy(
                            Book::getAuthor,
                            Collectors.averagingDouble(Book::getRating)
                            ));
            authorAverage.forEach((a,r) -> System.out.println(a + " - " + r));

        // Calculate the total number of pages for all books
        System.out.println("\n");
       int total = books.stream()
                .mapToInt(Book::getPages)
                .sum();
        System.out.println(total);
    }
}
