package ahusain.collection.edigest.map;

import java.util.IdentityHashMap;
import java.util.Map;

public class IdentityHashMapDemo {
    public static void main(String[] args) {
        String string1 = new String("Key");
        String string2 = new String("Key");
        System.out.println(System.identityHashCode(string1));
        System.out.println(System.identityHashCode(string2));
// uses default Object HashCode and check equality by == operator unlike, normal HashMaps
        Map<String, Integer> map = new IdentityHashMap<>();
        map.put(string1, 1);
        map.put(string2, 2);

    }
}
