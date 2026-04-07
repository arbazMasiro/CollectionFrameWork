package ahusain.collection.edigest.stream;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.IntSummaryStatistics;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class CollectorsDemo {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Guru", "Chaman", "Bheem", "Chaman");
        List<Integer> number = Arrays.asList(1, 2, 3, 4, 5, 6);
        // 3. Collecting to a Specific Collection
        ArrayDeque<Integer> collect = number
                .stream()
                .collect(Collectors.toCollection(ArrayDeque::new));

        // 4. Joining Strings
        // Concatenates stream elements into a single String
        String concatinatedString = names.stream().map(String::toUpperCase).collect(Collectors.joining(", "));
        System.out.println(concatinatedString);

        // 5. Summerizing Data
        // Generates statistics summery (count, sum, min, max, average)
        IntSummaryStatistics statistics = number.stream().collect(Collectors.summarizingInt(x -> x));
        System.out.println("Count: " + statistics.getCount());
        System.out.println("Sum: " + statistics.getSum());
        System.out.println("Min: " + statistics.getMin());
        System.out.println("Max: " + statistics.getMax());
        System.out.println("Average: " + statistics.getAverage());

        // 6. Calculating Averages
        System.out.println(number.stream().collect(Collectors.averagingInt(x->x)));

        // 7. Counting elements
        Long count = number.stream().collect(Collectors.counting());
        System.out.println("Count: " + count);

        // 8. Grouping Elements
        List<String> words = Arrays.asList("hello", "world", "java", "streams", "collections");
        System.out.println(" Grouping Elements.........................");
        System.out.println(words.stream().collect(Collectors.groupingBy(x -> x.length())));
        System.out.println(words.stream().collect(Collectors.groupingBy(String::length, Collectors.joining(", "))));
        System.out.println(words.stream().collect(Collectors.groupingBy(String::length, Collectors.counting())));
        TreeMap<Integer, Long> treeMap = words.stream().collect(Collectors.groupingBy(String::length, TreeMap::new, Collectors.counting()));
        System.out.println(treeMap);

        // 9. Partitioning Elements
        // Partitions elements into two groups (true & false) based on a predicate
        System.out.println("Partitioning Elements: " + words.stream().collect(Collectors.partitioningBy(x -> x.length() > 5)));

        // 10. Mapping and Collecting
        // Applies a mapping function before collecting
        List<String> mappedWords = words.stream().collect(Collectors.mapping(x -> x.toUpperCase(), Collectors.toList()));
        System.out.println("Mapping and Collecting: " + mappedWords);

        // Example 2: Counting word occurrence
        String sentence = "hello world Java world";
        Map<String, Long> collect1 = Arrays.stream(sentence.split(" ")).collect(Collectors.groupingBy(x -> x, Collectors.counting()));
        System.out.println("Counting word occurrence: " + collect1);

        // Example 5: Creating Map from Stream Elements
        Map<String, Integer> map = words.stream().collect(Collectors.toMap(x -> x.toUpperCase(), x -> x.length()));
        System.out.println(map);

        // Example 6 with toMap's merge function
        List<String> fruits = Arrays.asList("Apple", "Banana", "Mango", "Apple", "Banana", "Mango", "Kiwi", "Apple");
        LinkedHashMap<String, Integer> linkedHashMap = fruits.stream().collect(Collectors.toMap(k -> k.toUpperCase(), v -> 1, (x, y) -> x + y, () -> new LinkedHashMap<>()));
        System.out.println(linkedHashMap);


    }
}
