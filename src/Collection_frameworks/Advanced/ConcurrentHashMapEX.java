package Collection_frameworks.Advanced;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentHashMapEX {
    public static void main(String[] args) {
        //Map<Integer,Integer> map = new HashMap<Integer,Integer>();
        //Map<Integer,Integer> map = new TreeMap<>();
        Map<Integer, Integer> map = new ConcurrentHashMap<>();

        map.put(1, 121);
        map.put(2, 131);
        map.put(3, 141);
        map.put(4, 151);

        map.forEach((k, v) -> {    // ConcurrentModificationException
            //map.remove(k);
            map.put(5, 234);
            System.out.println(k + " : " + v);
        });
    }
}
