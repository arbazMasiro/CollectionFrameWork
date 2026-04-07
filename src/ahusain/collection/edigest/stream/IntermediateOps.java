package ahusain.collection.edigest.stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class IntermediateOps {
    //Intermediate operations transform a stream into another Stream
    //They are lazy, meaning don't execute until a terminal operation is invoked

    public static void main(String[] args) {

        // 1. filter
        List<String> names = Arrays.asList("Guru", "Chaman", "Bheem", "Chaman");
        Stream<String> filteredStream = names.stream().filter(x -> x.toLowerCase().startsWith("c"));
        //no filtering at this point
        long res = names.stream().filter(x -> x.toLowerCase().startsWith("c")).count();
        System.out.println(res);                                                  //   |--> Terminal Operation

        // 2. map
        long count = names.stream().map(String::toUpperCase).count();
        System.out.println("Uppercase Letters: " + count);

        // 3. sorted()
        names.stream().sorted((a, b) -> b.length() - a.length());

        // 4 distinct
        // 5. limit
        System.out.println(Stream.iterate(1, x -> x + 1).limit(100));

        // 6. skip
        System.out.println(Stream.iterate(1, x -> x + 1).skip(10).limit(100));

        // 7. flatMap
        // Handle streams of collections, or arrays where each element is itself a collection
        // Transform and flatten elements at the same time

        List<List<String>> listOfList = Arrays.asList(
                Arrays.asList("apple", "banana"),
                Arrays.asList("PineApple", "pomegranate"),
                Arrays.asList("kiwi", "orange"),
                Arrays.asList("graphs", "lemon")
        );
        System.out.println(listOfList.get(1).get(0));
        System.out.println(listOfList.stream()
                .flatMap(x -> x.stream())
                .map(String::toUpperCase).toList());

        List<String> sentences = Arrays.asList(
                "Hello World",
                "Java is powerful Language",
                "Flatmap is useful"
        );
        List<String> collect = sentences
                .stream()
                .flatMap(sentence -> Arrays.stream(sentence.split(" ")))
                .map(String::toUpperCase)
                .collect(Collectors.toList());
        System.out.println(collect);

    }
}
