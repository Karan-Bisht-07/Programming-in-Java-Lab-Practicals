package javapracticals;

// Lab 50-51 : Lambda
import java.util.*;
import java.util.function.*;
public class Lab50_51_Lambda {
    static class Employee {
        String name;
        int salary;
        Employee(String n,int s) {
            name=n;
            salary=s;
        }
        public String toString() {
            return name+" "+salary;
        }
    }
    public static void main(String[] args) {
        List<Employee> e=new ArrayList<>(Arrays.asList(new Employee("Aman",40000),new Employee("Riya",50000)));
        e.sort(new Comparator<Employee>() {
            public int compare(Employee a,Employee b) {
                return Integer.compare(a.salary,b.salary);
            }
        }
        );
        System.out.println(e);
        e.sort((a,b)->Integer.compare(b.salary,a.salary));
        Predicate<Employee> filter=x->x.salary>40000;
        Function<Employee,String> transform=x->x.name;
        Consumer<String> display=System.out::println;
        Supplier<Employee> generate=()->new Employee("New",30000);
        e.add(generate.get());
        for(Employee x:e)if(filter.test(x))display.accept(transform.apply(x));
    }
}
