package ahusain.collection.edigest.map;

import java.util.EnumMap;

public class EnumMapDemo {

    // array bucket create with same size as Enum
    // no hashing, index (ordinal) used of enum
    // Faster than hashmap
    // memory efficient
    public static void main(String[] args) {
    EnumMap<Day, String> map = new EnumMap<>(Day.class);
    map.put(Day.MONDAY, "GYM");
    map.put(Day.WEDNESSDAY, "GYM");
    map.put(Day.THURSDAY, "GYM");
    map.put(Day.SUNDAY, "GYM");
        System.out.println(map);

    }
}

enum Day{
    THURSDAY, WEDNESSDAY, MONDAY, SUNDAY
}
