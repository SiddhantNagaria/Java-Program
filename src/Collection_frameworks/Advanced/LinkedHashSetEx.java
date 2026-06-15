package Collection_frameworks.Advanced;

import java.util.LinkedHashSet;
import java.util.Set;

public class LinkedHashSetEx {
    public static void main(String[] args) {
        Set<String> set = new LinkedHashSet<String>();

        set.add("Siddhant");
        set.add("Rahul");
        set.add(null);
        set.add("Rishabh");
        set.add(null);
        set.add("Siddhant");

        set.forEach(System.out::println);
    }
}
