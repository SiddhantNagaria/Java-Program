package ComparableAndComparator;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

class Employee implements Comparable<Employee>{
    private int id;
    private String name;
    private double salary;

    public Employee(int id, String name, double salary) {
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

    @Override
    public int compareTo(Employee e1) {
        if(salary==e1.salary)return 0;
        else if (salary>e1.salary)return 1;
        else return -1;
    }
}

public class ComparableEx {
    public static void main(String[] args) {
        List<Employee> l = new ArrayList<Employee>();
        l.add(new Employee(121,"Siddhant",56000.00));
        l.add(new Employee(131,"Rahul",46000.00));
        l.add(new Employee(141,"Rishabh",36000.00));
        l.add(new Employee(151,"Rohit",40000.00));
        l.add(new Employee(171,"Paul",34000.00));

        Collections.sort(l);
        //System.out.println(l);

        l.forEach(System.out::println);
    }
}
