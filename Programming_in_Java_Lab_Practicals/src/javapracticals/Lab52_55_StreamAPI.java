package javapracticals;

// Lab 52-55 : StreamAPI
import java.util.*;
public class Lab52_55_StreamAPI {
    public static void main(String[] args) {
        List<Integer> n=Arrays.asList(5,2,4,2,8,1);
        System.out.println(n.stream().filter(x->x%2==0).map(x->x*x).sorted().distinct().skip(1).limit(2).collect(java.util.stream.Collectors.toList()));
        System.out.println(n.stream().count());
        System.out.println(n.stream().min(Integer::compare));
        System.out.println(n.stream().max(Integer::compare));
        System.out.println(n.stream().findFirst());
        System.out.println(n.stream().anyMatch(x->x>5));
        System.out.println(n.stream().reduce(0,Integer::sum));
        int sum=0;
        for(int x:n)sum+=x;
        System.out.println("Loop sum: "+sum);
    }
}
