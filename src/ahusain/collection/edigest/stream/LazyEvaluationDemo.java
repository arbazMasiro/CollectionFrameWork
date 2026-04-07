package ahusain.collection.edigest.stream;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class LazyEvaluationDemo {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Alice", "Bou", "Ryan", "Ali");
        Stream<String> stream = names.stream().filter(
                x -> {
                    System.out.println("Filtering Names: " + x);
                    return x.length() > 3;
                }
        );

        System.out.println("Before terminal Operation....");

        Set<String> collect = stream.collect(Collectors.toSet());
        System.out.println("After terminal Operation");
        System.out.println(collect);

    }
}
