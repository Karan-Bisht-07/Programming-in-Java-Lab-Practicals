package javapracticals;

// Lab 58-60 : GenericsFileHandling
import java.util.*;
import java.io.*;
import java.nio.file.*;
public class Lab58_60_GenericsFileHandling {
    static class Box<T> {
        T value;
        void store(T v) {
            value=v;
        }
        T get() {
            return value;
        }
    }
    static class Student {
        int id;
        String name;
        int marks;
        Student(int i,String n,int m) {
            id=i;
            name=n;
            marks=m;
        }
        public String toString() {
            return id+","+name+","+marks;
        }
    }
    public static void main(String[] args)throws IOException {
        Box<String> a=new Box<>();
        a.store("Java");
        Box<Integer>b=new Box<>();
        b.store(10);
        Box<Student> c=new Box<>();
        c.store(new Student(1,"Aman",80));
        System.out.println(a.get()+" "+b.get()+" "+c.get());
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter CSV path");
        String input=sc.nextLine().trim();
        Path path=Paths.get(input.isEmpty()?"students.csv":input);
        ArrayList<Student> list=new ArrayList<>();
        try(BufferedReader r=Files.newBufferedReader(path)) {
            String line;
            while((line=r.readLine())!=null) {
                String[] f=line.split(",",-1);
                if(line.equals("id,name,marks"))continue;
                try {
                    if(f.length!=3||f[1].trim().isEmpty())throw new IllegalArgumentException();
                    int id=Integer.parseInt(f[0].trim()),m=Integer.parseInt(f[2].trim());
                    if(id<=0||m<0||m>100)throw new IllegalArgumentException();
                    list.add(new Student(id,f[1],m));
                }
                catch(IllegalArgumentException e) {
                    System.out.println("Invalid row: "+line);
                }
            }
        }
        System.out.println("Enter ID and new marks");
        int id=sc.nextInt(),m=sc.nextInt();
        if(m>=0&&m<=100)for(Student s:list)if(s.id==id) {
            s.marks=m;
            System.out.println(s);
        }
        try(BufferedWriter w=Files.newBufferedWriter(path.resolveSibling("updated_students.csv"))) {
            w.write("id,name,marks");
            w.newLine();
            for(Student s:list) {
                w.write(s.toString());
                w.newLine();
            }
        }
    }
}
