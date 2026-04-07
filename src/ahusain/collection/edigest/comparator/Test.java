package ahusain.collection.edigest.comparator;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.ToIntFunction;

public class Test {
    public static void main(String[] args) {
//        List<Integer> values = new ArrayList<>();
//        values.add(346);
//        values.add(445);
//        values.add(768);
//        values.add(687);
//        values.add(682);
//
//        values.sort(new MyComparator());
//        System.out.println(values);

class CustomToIntFunction implements ToIntFunction<String>{

    @Override
    public int applyAsInt(String value) {
        return value.length();
    }
}


//class MyComparator implements Comparator<String> {
//    @Override
//    public int compare(String o1, String o2) {
//        return 0;
//    }
//}
//
        List<String> values = new ArrayList<>();
        values.add("Banana");
        values.add("Date");
        values.add("Guava");
        values.add("Apple");
        values.sort(Comparator.naturalOrder());
        System.out.println(values);

        List<Student> students = new ArrayList<>();
        students.add(new Student("Alica", "78.8"));
        students.add(new Student("Rihan", "85.3"));
        students.add(new Student("Aman", "708.8"));
        students.add(new Student("Mujammil", "89.6"));
        students.sort(Comparator.comparing(Student::getCgpa));
        for (Student student : students) {
            System.out.println(student.getName() + " : " + student.getCgpa());
        }



    }

}
