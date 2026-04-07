package ahusain.collection.edigest.generics.constructor;

public class AnotherBox<T> {

    private T value;

    public <U> AnotherBox(T value, U data) {
        System.out.println("Extra Data :  " + data);
        this.value = value;
    }

    public T getValue(){
        return value;
    }
}
class Test {
    public static void main(String[] args) {
        AnotherBox<Integer> ab = new AnotherBox<>(67890, "Integer Data");
        AnotherBox<String> abb = new AnotherBox<>("Double data", 56789);

    }
}

