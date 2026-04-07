package ahusain.collection.edigest.comparator;

import java.util.function.Function;

public class Student implements Comparable<Student>, Function<Student, Integer> {

    private String name;
    private String cgpa;

    public Student(String name, String cgpa) {
        this.name = name;
        this.cgpa = cgpa;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCgpa() {
        return cgpa;
    }

    public void setCgpa(String cgpa) {
        this.cgpa = cgpa;
    }

    @Override
    public int compareTo(Student o) {
        int compare = Double.compare(Double.parseDouble(this.cgpa) - Double.parseDouble(o.cgpa), 0);
        if (compare == 0){
            return apply(o);
        }
        return compare;
    }


    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", cgpa='" + cgpa + '\'' +
                '}';
    }

    @Override
    public Integer apply(Student s) {
        return this.name.compareTo(s.name);
    }
}
