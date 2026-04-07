package ahusain.collection.edigest.generics.wildcard;

import java.util.Arrays;
import java.util.List;

/**
 * We will use the Wildcard (?) when doing read only work,
 * and use T <Type Parameter> when returning something
 **/
public class Main {
    public static void main(String[] args) {
        print(Arrays.asList(43, 4, 34, 3, 2, 52, 456, 23));
        Object firstElement = getFirstElement(Arrays.asList(43, 4, 34, 3, 2, 52, 456, 23));
        System.out.println(firstElement);
        System.out.println(sum(Arrays.asList(232, 34.45, 656)));

        List<? super Integer> list = Arrays.asList(23, 34, 45);
        /* list.add(4567); */


        List<? extends Number> listt = Arrays.asList(23, 34, 45);
        /* list.add(4567); */


    }

    public static void print(List<?> list) {
        for (Object object : list) {
            System.out.print(object + " ");
        }
        System.out.println();
    }

    public static <T> T getFirstElement(List<T> list) {
        return list.get(0);
    }

    public static void copyElement(List<?> source, List<?> destination) {
        for (Object object : source) {
            //destination.add(object);
        }
    }

    /**
     * Upper Bound
     **/
    public static double sum(List<? extends Number> numbers) {


        double sum = 0;
        for (Number number : numbers) {
            sum += number.doubleValue();
        }
        return sum;
    }

    /**
     * Lower Bound
     **/
    public static void printNumbers(List<? super Integer> list) {
        for (Object number : list) {
            System.out.println(number);
        }
    }

}
