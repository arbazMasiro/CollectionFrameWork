package ahusain.collection.edigest.map;

import java.util.NavigableMap;
import java.util.SortedMap;
import java.util.TreeMap;

public class SortedMapDemo {
    public static void main(String[] args) {
        SortedMap<Integer, String> map = new TreeMap<>((a, b) -> b-a);
        map.put(1, "One");
        map.put(3, "Three");
        map.put(2, "Two");
        map.firstKey();
        map.lastKey();
        map.headMap(6);
        System.out.println("Comparator: " + map.comparator());
        // Navigable Map
        NavigableMap<Integer, String> navigableMap = new TreeMap<>();
        navigableMap.put(1, "One");
        navigableMap.put(3, "Three");
        navigableMap.put(2, "Two");
        System.out.println(navigableMap.higherEntry(3));
        System.out.println(navigableMap.lowerKey(3));
        System.out.println(navigableMap.lowerEntry(3));
        System.out.println(navigableMap.ceilingEntry(3));
        System.out.println(navigableMap.descendingKeySet());
    }
}
