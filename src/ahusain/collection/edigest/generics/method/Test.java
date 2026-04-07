package ahusain.collection.edigest.generics.method;

import java.util.Arrays;

public class Test {

    public static void main(String[] args) {

        Integer[] intArray = {1, 2, 3, 4, 5};
        String[] strArray = {"A", "B", "C"};
        printArray(intArray);
        printArray(strArray);
        display(3);
        display(3.);
    }


    public static <T> void display(T element){
        System.out.println("Generic Element : " + element);
    }

    public static void display(Integer element){
        System.out.println("Integer Element : " + element);
    }

    public static <T> void printArray(T[] array) {
        for (T element : array) {
            System.out.print(element + " ");
        }
        System.out.println();
    }
}
