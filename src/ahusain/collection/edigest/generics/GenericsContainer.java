package ahusain.collection.edigest.generics;

public class GenericsContainer<T> implements Container<T> {


    private T item;

    @Override
    public void add(T item) {
        this.item = item;
    }

    @Override
    public T get() {
        return item;
    }
}
