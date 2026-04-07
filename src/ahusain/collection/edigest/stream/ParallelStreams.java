package ahusain.collection.edigest.stream;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Stream;

public class ParallelStreams {
    public static void main(String[] args) {
        // A type of stream that enables the parallel processing of the elements
        // Allow multiple threads to process parts of the stream simultaneously
        // This can significantly improve performance while working with large data sets
        // Workload is distributed across multiple threads
        long startTime = System.currentTimeMillis();
        List<Integer> list = Stream.iterate(1, x -> x + 1).limit(20000).toList();
        List<Long> factorialStream;
        long endTime = System.currentTimeMillis();
        System.out.println("Time Taken by sequential Stream:: " + (endTime - startTime) + "ms");


        startTime = System.currentTimeMillis();
        factorialStream = list.parallelStream().map(ParallelStreams::factorial).toList();
        endTime = System.currentTimeMillis();
        System.out.println("Time Taken by Parallel Stream:: " + (endTime - startTime) + "ms");
        System.out.print("Factorial:: " + factorialStream);

        // Parallel streams are most effective for CPU-intensive or large datasets where tasks are independent
        // They may add overhead for simple tasks or small datasets

        //Cumulative Sum
        // [1,2,3,4,5] --> [1, 3, 6, 10, 15]
        List<Integer> num = Arrays.asList(1, 2, 3, 4, 5);
        AtomicInteger sum = new AtomicInteger(0);
        List<Integer> cumulativeSum = num.parallelStream().map(x -> {
            int i =  x + sum.get();
            System.out.println(i);
            sum.set(i);
            System.out.println("Sum: " + sum);
            return i;
        }).toList();
        System.out.println("Expected Result : [1, 3, 6, 10, 15] ");
        System.out.println("Actual result with Stream: " + cumulativeSum);
    }

    public static long factorial(int n) {
        long factorial = 1;
        for (int i = 2; i < n; i++) {
            factorial *= i;
        }
        return factorial;
    }
}
