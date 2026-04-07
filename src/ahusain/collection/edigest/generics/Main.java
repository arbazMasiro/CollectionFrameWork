package ahusain.collection.edigest.generics;

import javax.print.DocFlavor;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {
        Box<Double> box = new Box<>();

        box.setName(79090.9d);
        box.setValue(6899.0d);
        System.out.println(box.getName());
        System.out.println(box.getValue());

    }


}
