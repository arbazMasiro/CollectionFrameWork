package ahusain.collection.edigest.stream;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class StreamDemo {
    public static void main(String[] args) {
        // what is Stream -->
        // Stream process collections of data in a functional and declarative manner
        // Simplify Data Processing
        // Embrace Functional Programming
        // Improve Readability and Maintainability
        // Enable Easy Parallelism

        //What is Stream ?
        // a Sequence of elements supporting various operations

        //HOW TO USE STREAM ??
        // Source --> intermediate Operation & lastly terminal Operations

//                      source
//                        |
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        Set<String> collect = numbers.stream().
                filter(x -> x % 2 == 0).map(x -> "Number: " + x)
                .collect(Collectors.toSet());
        System.out.println(collect);


//        Java Streams work in two phases:
//        Intermediate Operations --> transform or filter data; return a new Stream
//        Terminal Operations --> produce a result (value, collection, count, etc.); end the stream

       /*
        Type	                     Operation Examples
        Intermediate	      filter, map, flatMap, distinct, sorted,
                              limit, skip, peek, takeWhile, dropWhile

        Terminal	          collect, reduce, forEach, count, anyMatch,
                              allMatch, noneMatch, findFirst, findAny, sum, average, min, max
        */

    }
}
