package Collection_frameworks.Advanced;

import java.util.Map;

public class LinkedHashMap {
    public static void main(String[] args) {
        Map<Integer, Integer> map = new java.util.LinkedHashMap<>();

        map.put(1, 121);
        map.put(2, 131);
        map.put(3, 151);
        map.put(null, 124);
        map.put(1, 171);
        map.put(4, 121);
        map.put(null, 125);
        map.put(6, null);
        map.put(8, null);
        map.put(6, null);

        map.entrySet().stream().forEach(System.out::println);
    }
}
