package ahusain.collection.edigest.map;

import java.util.LinkedHashMap;
import java.util.Map;

public class LinkedHashMapDemo {
    public static void main(String[] args) {
        LinkedHashMap<String, Integer> linkedHashMap = new LinkedHashMap<>(16, 0.75f, true);
        linkedHashMap.put("Alice", 56);
        linkedHashMap.put("Bob", 67);
        linkedHashMap.put("Peter", 60);
        linkedHashMap.get("Alice"); // whenever access order in enabled, then if we access any value, it goes in down, like == LRU(Least Recently Used)
        System.out.println("linkedHashMap = " + linkedHashMap);

        //==================LRU Cache=============
        LRUCache<String, Integer> lruMap = new LRUCache<>(3);
        lruMap.put("Alice", 90);
        lruMap.put("Amjad", 89);
        lruMap.put("Rahel", 80);
        lruMap.get("Alice");
        lruMap.put("Reran", 78);
        System.out.println("lruMap = " + lruMap);
    }
}

class LRUCache<K,V> extends LinkedHashMap<K, V>{
    private final int capacity;

    public LRUCache(int capacity){
        super(capacity, 0.75f, true);
        this.capacity = capacity;
    }

    @Override
    protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
      return this.size() > capacity;
    }
}

