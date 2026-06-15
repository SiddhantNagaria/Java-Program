package Collection_frameworks.Advanced;

public class Theory {

/*

COLLECTION FRAMEWORK ADVANCED

1. LinkedHashSet
- It is non-synchronized.
- It maintains insertion order.
- Duplicate elements are not allowed.
- It allows at most one null element.
- Internally it uses LinkedHashMap.


2. LinkedHashMap
- It is non-synchronized.
- It maintains insertion order.
- It allows one null key.
- It allows multiple null values.
- Internally it uses HashMap + Doubly Linked List.


3. Fail Fast vs Fail Safe Iterator

Fail Fast Iterator
- It works on the original collection.
- If the collection is structurally modified
  during iteration (except Iterator.remove()),
  it throws ConcurrentModificationException.
Examples:
- ArrayList
- HashSet
- HashMap

Example:
for(String s : list){
    list.add("Java");
}

Output:
ConcurrentModificationException

Fail Safe Iterator
- It works on a copy (snapshot) of the collection.
- Modification during iteration is allowed.
- It does not throw ConcurrentModificationException.

Examples:
- CopyOnWriteArrayList
- CopyOnWriteArraySet
- ConcurrentHashMap


4. ConcurrentHashMap
- It is thread-safe.
- Introduced in JDK 5.
- Used in multithreading environments.
- It does not allow null key.
- It does not allow null value.
- It provides better performance than Hashtable.
- It is considered a fail-safe iterator collection.

--------------------------------------------------

5. How HashMap Internally Works?
--------------------------------

Step 1:
hashCode() of the key is calculated.

↓

Step 2:
Hash is converted into a bucket index.

↓

Step 3:
Object is stored inside that bucket.

↓

Step 4:
If collision occurs,
multiple entries are stored in the same bucket.

Java 7:
Collision handled using Linked List.

Java 8:
If bucket size >= 8
and table capacity >= 64,
Linked List is converted into Red-Black Tree.

↓

Step 5:
During retrieval,

hashCode()

↓

bucket

↓

equals()

↓

value is returned.

Keywords:

hashCode()
bucket
collision
equals()
Red-Black Tree


6. Comparable vs Comparator

Comparable
- Package: java.lang
- Method: compareTo()
- Used for natural sorting.
- Sorting logic is written inside the class.
- Supports single sorting sequence.

Example:
class Employee implements Comparable<Employee>{
    public int compareTo(Employee e){
        return this.id - e.id;
    }
}

Comparator
- Package: java.util
- Method: compare()
- Used for custom sorting.
- Sorting logic is written outside the class.
- Supports multiple sorting sequences.

Example:
Comparator<Employee> c =
(a,b) -> a.getName().compareTo(b.getName());

Difference

Comparable
- compareTo()
- java.lang
- Inside class
- Natural ordering
- Single sorting

Comparator
- compare()
- java.util
- Outside class
- Custom ordering
- Multiple sorting

--------------------------------------------------
Frequently Asked Interview Questions

1. HashMap vs Hashtable

2. HashMap vs ConcurrentHashMap

3. HashSet vs LinkedHashSet

4. TreeSet vs HashSet

5. Comparable vs Comparator

6. Fail Fast vs Fail Safe

7. How HashMap internally works?

8. Why ConcurrentHashMap does not allow null key/value?

9. Difference between synchronized and concurrent collections?

10. Why Java 8 uses Red-Black Tree in HashMap?

*/
}
