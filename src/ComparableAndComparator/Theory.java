package ComparableAndComparator;

public class Theory {

/*

COMPARABLE vs COMPARATOR IN JAVA


1. Comparable
Comparable is an interface present in java.lang package.
It is used to provide the natural/default sorting order of objects.

Method:
int compareTo(Object obj)

Syntax:
class Employee implements Comparable<Employee>{
    @Override
    public int compareTo(Employee e){
        return this.id - e.id;
    }
}

Example:

Employee
↓
compareTo()
↓
Sorting by ID

Characteristics:
- Present in java.lang package.
- Uses compareTo() method.
- Sorting logic is written inside the class.
- Used for natural/default sorting.
- Supports only one sorting sequence.

Examples:
Collections.sort(list);
Arrays.sort(array);


2. Comparator
Comparator is an interface present in java.util package.
It is used to provide custom sorting order of objects.

Method:
int compare(Object o1,Object o2)

Syntax:
Comparator<Employee> c =
(a,b) -> a.getSalary() - b.getSalary();

Collections.sort(list,c);

Example:
Employee
↓
Comparator
↓
Sort by Salary

Characteristics:
- Present in java.util package.
- Uses compare() method.
- Sorting logic is written outside the class.
- Used for custom sorting.
- Supports multiple sorting sequences.

Examples:
Sort by ID
Sort by Name
Sort by Salary
Sort by Age


3. Difference Between Comparable and Comparator

Comparable
- Interface
- Package: java.lang
- Method: compareTo()
- Sorting logic inside class
- Natural ordering
- Single sorting sequence


Comparator
- Interface
- Package: java.util
- Method: compare()
- Sorting logic outside class
- Custom ordering
- Multiple sorting sequences


4. Return Values

compareTo()/compare()

Returns:
< 0  → current object is smaller
= 0  → both objects are equal
> 0  → current object is greater

Example:
10 - 20 = -10

means 10 comes before 20
20 - 10 = 10
means 20 comes after 10


5. Ascending Order
Comparator.comparing(Employee::getSalary)
or
(a,b) -> a.getSalary() - b.getSalary()

6. Descending Order
Comparator.comparing(Employee::getSalary)
          .reversed()

or

(a,b) -> b.getSalary() - a.getSalary()

7. Java 8 Example
list.stream()
    .sorted(
        Comparator.comparing(Employee::getName)
    )
    .forEach(System.out::println);


Descending:
list.stream()
    .sorted(
        Comparator.comparing(Employee::getName)
                  .reversed()
    )
    .forEach(System.out::println);


8. Interview Questions

Q1. Difference between Comparable and Comparator?
Answer:
Comparable is used for natural sorting and uses
compareTo() method. The sorting logic is written
inside the class.

Comparator is used for custom sorting and uses
compare() method. The sorting logic is written
outside the class and multiple sorting sequences
can be created.


Q2. Which package?
Comparable → java.lang
Comparator → java.util


Q3. Which method?
Comparable → compareTo()
Comparator → compare()


Q4. Which supports multiple sorting?
Comparator


Q5. Which modifies the original class?
Comparable
Comparator does not require modifying the class.


Shortcut to Remember

Comparable
compareTo()
↓
Inside Class
↓
Natural Sorting
↓
One Sorting


Comparator
compare()
↓
Outside Class
↓
Custom Sorting
↓
Multiple Sorting

*/
}
