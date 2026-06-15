package ComparableAndComparator;

import java.util.*;

class Customer {
    private int id;
    private String name;
    private double salary;

    public Customer(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Employee{" + "id=" + id + ", name='" + name + '\'' + ", salary=" + salary + '}';
    }
}

class NameComparator implements Comparator<Customer> {
    @Override
    public int compare(Customer c1, Customer c2) {
        return c1.getName().compareTo(c2.getName());
    }
}

class SalaryComparator implements Comparator<Customer> {

    @Override
    public int compare(Customer c1, Customer c2) {
        if (c1.getSalary() == c2.getSalary()) {
            return 0;
        } else if (c1.getSalary() > c2.getSalary()) {
            return 1;
        } else {
            return -1;
        }
    }
}

public class ComparatorEx {
    public static void main(String[] args) {
        List<Employee> l = new ArrayList<Employee>();
        l.add(new Employee(121, "Siddhant", 56000.00));
        l.add(new Employee(131, "Rahul", 46000.00));
        l.add(new Employee(141, "Rishabh", 36000.00));
        l.add(new Employee(151, "Rohit", 40000.00));
        l.add(new Employee(171, "Paul", 34000.00));

        Collections.sort(l);
        //System.out.println(l);

        l.forEach(System.out::println);
    }
}
