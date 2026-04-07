package ahusain.collection.edigest.generics;

//Bounded Type Parameter Generics
public class Box<T extends Number> {

    private T value;

    public T getName() {
        return name;
    }

    public void setName(T name) {
        this.name = name;
    }


    private T name;

    public T getValue(){
        return this.value;
    }

    public void setValue(T value){
        this.value = value;
    }
}
