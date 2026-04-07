package ahusain.collection.edigest.stream;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class Streams {

    //Streams

    //Java 8 --> minimal code, functional programming
    //Java 8 --> lambda Expression, Streams, Date & Time API


    //Lambda Expression is am anonymous Function (no name, no return type, and no access modifier)
    Thread thread = new Thread(() -> {
        System.out.println("sout");

    });

    public static void main(String[] args) {
        Predicate<String> predicate = x -> x.length() % 2 == 0;
        System.out.println(predicate.test("Hello"));


        //Method Reference --> use method without & in place of lambda expression
        List<String> students = Arrays.asList("Mohan", "Sohan", "Kalua");
        students.forEach(System.out::println);

        //Constructor Reference -->
        List<String> student = Arrays.asList("A", "B", "C");
        Set<String> collect = student.stream()
                .map(x -> new Phone(x).toString().toUpperCase())
                .sorted()
                .collect(Collectors.toCollection(LinkedHashSet::new));
        System.out.println(collect);

    }


}

class Phone {
    String name;

    public Phone(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Phone{" +
                "name='" + name + '\'' +
                '}';
    }
}



