package ahusain.collection.edigest.stream;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class TerminalOps {
    public static void main(String[] args) {
        List<Integer> num = List.of(1, 2, 3, 4, 5, 6, 7, 8);

        // 1. collect
        Set<Integer> collect = num.stream().skip(4).collect(Collectors.toSet());
        System.out.println(collect);

        // 2. forEach
        num.stream().forEach(System.out::println);

        // 3. reduce : Combines elements to produce a single result
        List<String> names = Arrays.asList("Guru", "Chaman", "Bheem", "Chaman");
        Optional<String> optionalString = names.stream().distinct().reduce((x, y) -> x + " " + y);
        String string = optionalString.get();
        System.out.println(string);

        // 4. count()

        // 5. anyMatch, allMatch, noneMatch --> short circuit methods
        System.out.println(num.stream().anyMatch(x -> x % 2 == 1));
        boolean allMatch = num.stream().allMatch(x -> x > 0);
        System.out.println(allMatch);

        boolean noneMatch = num.stream().noneMatch(x -> x < 0);
        System.out.println(noneMatch);

        // 6. findFirst, findAny --> short circuit methods
        Integer i = num.stream().findFirst().get();
        System.out.println(i);

        System.out.println(num.stream().findAny().get());

        //Example : Counting Occurrence of characters
        String sentence = "Hello World";
        System.out.println(sentence.chars().filter(x -> x == 'l').count());

        // Example
        // Streams cannot be reused after a terminal operation has been called
        Stream<String> stream = names.stream();
        stream.forEach(System.out::println);
               // |--> terminal operation
        List<String> list = stream.map(String::toUpperCase).toList(); //exception
        System.out.println(list);
    }
}
