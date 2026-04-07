package ahusain.collection.edigest.map;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

public class HashMapp {
    public static void main(String[] args) {
        HashMap<Integer, String> map = new HashMap<>();
        map.put(3, "Bob");
        map.put(1, "Arbaz");
        map.put(2, "Arham");/// ===========HashMap can store 805 Million entries========
        Set<Integer> integers = map.keySet();
        System.out.println("Set of all Keys = " + integers);
        System.out.println(map);

        System.out.println(map.get(3));
        String string = map.get(4);
        System.out.println(string);

        System.out.println(map.containsKey(4));
        System.out.println(map.containsValue("Bob"));

        for (int set : map.keySet()){
            System.out.println(set + " : " + map.get(set) + " ");
        }
        Set<Map.Entry<Integer, String>> entries = map.entrySet();
        System.out.println("entries: "+entries);

        for (Map.Entry<Integer, String> entry : entries){
            entry.setValue(entry.getValue().toUpperCase());
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
        System.out.println(map);



    }
}
