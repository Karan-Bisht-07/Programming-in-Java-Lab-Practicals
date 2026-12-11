package javapracticals;

// Lab 01-03 : Collections
import java.util.*;
public class Lab01_03_Collections {
    static class Student {
        int rollNo, marks;
        String name;
        Student(int r,String n,int m) {
            rollNo=r;
            name=n;
            marks=m;
        }
        public String toString() {
            return rollNo+" "+name+" "+marks;
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        ArrayList<Student> list=new ArrayList<>();
        HashSet<Integer> ids=new HashSet<>();
        HashMap<Integer,Student> map=new HashMap<>();
        while(true) {
            System.out.println("1 Add 2 Display 3 Search 4 Update 5 Delete 6 Sort 7 Exit");
            int c=sc.nextInt();
            if(c==7)break;
            switch(c) {
                case 1: int id=sc.nextInt();
                String name=sc.next();
                int marks=sc.nextInt();
                if(ids.add(id)) {
                    Student s=new Student(id,name,marks);
                    list.add(s);
                    map.put(id,s);
                    System.out.println("Student added successfully");
                }
                else System.out.println("Duplicate ID");
                break;
                case 2: System.out.println(list);
                break;
                case 3:System.out.println(map.get(sc.nextInt()));
                break;
                case 4:Student s=map.get(sc.nextInt());
                int m=sc.nextInt();
                if(s!=null)s.marks=m;
                break;
                case 5:int r=sc.nextInt();
                list.remove(map.remove(r));
                ids.remove(r);
                break;
                case 6:list.sort(Comparator.comparingInt((Student x)->x.marks).reversed());
                System.out.println(list);
                break;
            }
        }
    }
}
