package ahusain.collection.edigest.map;

import java.util.Map;

public class UnmodifiableMapDemo {
    public static void main(String[] args) {
        Map.of("Key", 78);
        Map.ofEntries(Map.entry("Key", "Value"));
    }
}
