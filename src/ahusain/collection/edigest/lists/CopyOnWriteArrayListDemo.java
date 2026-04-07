package ahusain.collection.edigest.lists;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class CopyOnWriteArrayListDemo {
    public static void main(String[] args) {
        List<String> shoppingList = new CopyOnWriteArrayList<>();
        // "Copy on Write" means that whenever a write operation
        // like adding or removing an element
        // instead of directly modifying the existing list
        // a new copy of the list is created, and the modification is applied to that copy
        // This ensures that other threads reading the list while it's being modified are unaffected.

        // Read Operations: Fast and direct, since they happen on a stable list without interference from modifications.
        // Write Operations: A new copy of the list is created for every modification.
        // The reference to the list is then updated so that subsequent reads use this new list.

        shoppingList.add("Apple");
        shoppingList.add("banana");
        shoppingList.add("Mango");
        System.out.println("Initial Shopping List = " + shoppingList);
        for (String element : shoppingList) {
            if (element.equals("Mango")) {
                shoppingList.add("Pomegranate");
                System.out.println("element = " + element);
            }
        }
        System.out.println("Updated Shopping List = " + shoppingList);


        List<String> sharedList = new CopyOnWriteArrayList<>();
        sharedList.add("item1");
        sharedList.add("item2");
        sharedList.add("item3");
        sharedList.add("item4");
        Thread readerThread = new Thread(() -> {
            try {
                while (true) {
                    for (String item : sharedList) {
                        System.out.println("item = " + item);
                        Thread.sleep(100);
                    }
                }
            } catch (Exception e) {
                System.out.println("Exception in reader thread ): " + e);
            }
        });
        Thread writerThread = new Thread(() -> {
            try {
                sharedList.add("item1");
                System.out.println("Successfully added item1");
                Thread.sleep(100);
                sharedList.remove("item1");
                System.out.println("Successfully removed item1");
                Thread.sleep(100);
            } catch (Exception e) {
                System.out.println("Exception in writer thread ): " + e);
            }
        });
        readerThread.start();
        writerThread.start();
    }


}
