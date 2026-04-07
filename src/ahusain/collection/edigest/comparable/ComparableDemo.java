package ahusain.collection.edigest.comparable;

import ahusain.collection.edigest.comparator.MyComparator;
import ahusain.collection.edigest.comparator.Student;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ComparableDemo {
    public static void main(String[] args) {

    /*
    comparable is used for class to define there natural ordering
    can do with any pojo class
    */
//==========================COMPARABLE INTERNAL WORKING===================================
    // Check How_Comparable_Works.md File
    List<Student> list = new ArrayList<>();
    list.add(new Student("Alice", "78.90"));
    list.add(new Student("Arman", "70.23"));
    list.add(new Student("System", "70.23"));
    list.add(new Student("Peter", "67.09"));
//    list.sort(Comparator.comparing(Student::getCgpa).thenComparing(Student::getName));
list.sort(null);
        System.out.println(list);
    }
}
