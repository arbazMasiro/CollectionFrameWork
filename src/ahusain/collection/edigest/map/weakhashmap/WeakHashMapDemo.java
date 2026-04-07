package ahusain.collection.edigest.map.weakhashmap;

import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;

public class WeakHashMapDemo {
    public static void main(String[] args) { /// when we store string literals in String pool, these are strongly referenced
        Map<String, String> hashMap = new HashMap<>();
        WeakHashMap<String, String> weakHashMap = new WeakHashMap<>();
        String string1 = new String("KeyForHashMap"); // some memory address
        String string2 = new String("KeyForWeakHashMap"); // some different memory address


        hashMap.put(string1, "HashMapValue");
        weakHashMap.put(string2, "WeakHashMapValue");

        System.out.println("hashMap = " + hashMap);
        System.out.println("weakHashMap = " + weakHashMap);

        string1 = null;
        string2 = null;

        System.out.println("{ String1 ): " + string1 + " } -- { " +   "String2 ): " + string2 + " }");
        System.gc();
        // here we are suggesting GC to collect the garbage, because the keys now are null and,
        //no longer referencing to values

        /// Use WeakHashMap when you want the map entries to live only as long as the keys are alive elsewhere
        /// in your application. It's a self-cleaning map.
        System.out.println("After Setting NUll Key of  hashMap = " + hashMap);
        System.out.println("After Setting NUll Key of weakHashMap = " + weakHashMap);

        /// Use WeakHashMap when you want the map to automatically forget entries whose keys are no longer used anywhere else —
        /// ideal for caches, listener registries, or metadata stores attached to objects you don't own.


        /// /  WEAK HASHMAP Does not support 'null'

    }
}
