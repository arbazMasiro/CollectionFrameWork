package ahusain.collection.edigest.map;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class HashCodeAndEqualsContract {
    public static void main(String[] args) {
        Map<Person, String> map = new HashMap<>();
        Person person1 = new Person("Arbaz", 45);
        Person person2 = new Person("Alice", 90);
        Person person3 = new Person("Arbaz", 45);

        map.put(person1, "Engineer"); //hashCode1 --> index1
        map.put(person2, "Manager"); //hashCode2 --> index2
        map.put(person3, "Designer"); //hashCode1 --> index1 --> equals -> replace

        System.out.println("Size of Map = " + map.size());
        System.out.println("Value for Person 1 = " + map.get(person1));
        System.out.println("Value for Person 3 = " + map.get(person3));


    }
}

class Person{
    private final String name;
    private final Integer id;

    public Person(String name, Integer id) {
        this.name = name;
        this.id = id;
    }

    public String getName() {
        return this.name;
    }

    public Integer getId(){
        return this.id;
    }

    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", id=" + id +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || this.getClass() != o.getClass()) return false;
        Person person = (Person) o;
        return Objects.equals(name, person.name) && Objects.equals(id, person.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, id);
    }
}
