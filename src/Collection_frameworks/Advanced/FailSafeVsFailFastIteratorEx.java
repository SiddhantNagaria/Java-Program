package Collection_frameworks.Advanced;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class FailSafeVsFailFastIteratorEx {
    public static void main(String[] args) {
        //List<Integer> list = new ArrayList<>();
        List<Integer> list = new CopyOnWriteArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(1);

        Iterator<Integer> it = list.iterator();

        while(it.hasNext()){
            list.add(6);
            int digit = (int)it.next();     //  ConcurrentModificationException - Fail Fast Iterator - for ArrayList not copyonwriteAL
            System.out.println(digit);
        }
    }
}
