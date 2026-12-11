package javapracticals;

// Lab 56-57 : Collectors
import java.util.*;
import java.util.stream.Collectors;
public class Lab56_57_Collectors {
    static class Student {
        String name,group;
        double marks;
        Student(String n,String g,double m) {
            name=n;
            group=g;
            marks=m;
        }
        public String toString() {
            return name+" "+marks;
        }
    }
    public static void main(String[] args) {
        List<Student> s=Arrays.asList(new Student("Aman","G5",85),new Student("Riya","G6",40),new Student("Raj","G5",75));
        System.out.println(s.stream().collect(Collectors.toList()));
        System.out.println(s.stream().map(x->x.group).collect(Collectors.toSet()));
        System.out.println(s.stream().map(x->x.name).collect(Collectors.joining(", ")));
        System.out.println(s.stream().collect(Collectors.groupingBy(x->x.group)));
        System.out.println(s.stream().collect(Collectors.partitioningBy(x->x.marks>=50)));
        System.out.println(s.stream().collect(Collectors.counting()));
        System.out.println(s.stream().collect(Collectors.summarizingDouble(x->x.marks)));
    }
}
