package ahusain.collection.edigest.map.weakhashmap;

import java.lang.ref.WeakReference;

public class GC {
    public static void main(String[] args) {
        ///  STRONG REFERENCE
//        Phone phone = new Phone("Apple", "16 Pro Max");
//        phone = null;
//        System.out.println(phone);

        /// WEAK REFERENCE
        WeakReference<Phone> weakPhone = new WeakReference<>(new Phone("Apple", "16 Pro Max"));
        System.out.println("weakPhone = " + weakPhone.get());
//        try {
//            Thread.sleep(10000);
//        } catch (InterruptedException ignored) {
//        }
        System.gc();
        System.out.println(weakPhone.get());

    }
}

class Phone {
    String name;
    String model;

    public Phone(String name, String model) {
        this.name = name;
        this.model = model;
    }

    @Override
    public String toString() {
        return "Phone{" +
                "name='" + name + '\'' +
                ", model='" + model + '\'' +
                '}';
    }
}
