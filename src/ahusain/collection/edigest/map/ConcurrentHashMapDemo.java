package ahusain.collection.edigest.map;

import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentHashMapDemo {
    public static void main(String... args) {
        ConcurrentHashMap<String , String>  map = new ConcurrentHashMap<>();
        // Java 7
        //stores segment -- small hashMaps
        // write operation : only particular segment locks
        // all segments keeps free


        // Java 8 -- no segmentation
        //        --> Compare and Swap approach  --> no locking except resizing or locking
        // [CAS = Compare And Swap] Means:
        // IF table[index] == expected (null)
        //    THEN set table[index] = newNode  ✅
        //    ELSE do nothing, retry           ❌

       /**
       │
       └── has node? → synchronized(head)
                           │
                           ├── key exists? → update value
                           │
                           └── new key? → append node
                                              │
                                              └── chain > 8?
                                                  → TreeBin
                **/

       // if x still 45, then change it to 50 else don't change and retry
       //  put --> index
       // incremental resizing performs in ConcurrentHashMap, unlike regular HashMap
    }
}
