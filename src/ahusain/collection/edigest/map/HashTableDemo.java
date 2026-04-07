package ahusain.collection.edigest.map;

import java.util.Hashtable;

public class HashTableDemo {
    public static void main(String[] args) {
        /*
         * HashTable in synchronized
         * no null key or value
         * Legacy Class, replaces with ConcurrentHashMap
         * slower than HashMap, overhead of multiThreading
         * uses only LinkedList is case of Collision
         * All methods are synchronized
         * */
        /**
        Hashtable<Integer, String> ht = new Hashtable<>();
        ht.put(2, "Two");
        ht.put(1, "One");
        ht.put(3, "Three");
        System.out.println(ht);
        System.out.println("Value for key 2: " + ht.get(2));
        System.out.println("Does Key 3 exists: " + ht.contains(3));
        System.out.println(ht.remove(3));
**/

        Hashtable<Integer, String> hashMap = new Hashtable<>();
        Thread thread1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                hashMap.put(i, "Thread1");
            }
        });
        Thread thread2 = new Thread(() -> {
            for (int i = 1000; i < 2000; i++) {
                hashMap.put(i, "Thread1");
            }
        });
        thread1.start();
        thread2.start();
        try {
            thread1.join();
            thread2.join();
        } catch (Exception ignored) {
            ignored.printStackTrace();
        }
        System.out.println("Final Size of HashMap : " + hashMap.size());

    }
}
