package ahusain.collection.edigest.comparator;

import java.util.Comparator;

public class MyComparator implements Comparator<Student> {
    @Override
    public int compare(Student o1, Student o2) {
       double result = Double.compare(Double.parseDouble(o2.getCgpa()) - Double.parseDouble(o1.getCgpa()), 0);
       int reuslt = (int) result;

       if (reuslt == 0){
           reuslt = o1.getName().compareTo(o2.getName());
       }
       return reuslt;
    }
}


