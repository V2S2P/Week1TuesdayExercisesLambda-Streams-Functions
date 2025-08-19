Create a stream: list.stream()
Side-effect printing: .forEach(System.out::println)
Transform each element: .map(x -> ...)
Filter elements: .filter(x -> condition)
Collect into a list: .collect(Collectors.toList())
Sort: .sorted() or .sorted(Comparator.comparingInt(...))
Remove duplicates: .distinct()
Numbers: .mapToInt(...), then .sum(), .average(), etc.

Map is used when you want to transform from one type to another (If you want to transform a list of Strings to Person objects)