package javapracticals;

// Lab 40-42 : ResultSet
import java.sql.*;
import java.util.*;
public class Lab40_42_ResultSet {
    static Connection connect()throws SQLException {
        return DriverManager.getConnection("jdbc:mysql://localhost:3306/dsoops",System.getenv().getOrDefault("DB_USER","root"),System.getenv().getOrDefault("DB_PASSWORD",""));
    }
    static class Student {
        int id;
        String name,course;
        double marks;
        Student(int i,String n,String c,double m) {
            id=i;
            name=n;
            course=c;
            marks=m;
        }
        public String toString() {
            return id+" "+name+" "+course+" "+marks;
        }
    }
    public static void main(String[] args)throws SQLException {
        ArrayList<Student> list=new ArrayList<>();
        try(Connection c=connect();Statement s=c.createStatement();ResultSet r=s.executeQuery("SELECT * FROM Student")) {
            while(r.next())list.add(new Student(r.getInt(1),r.getString(2),r.getString(3),r.getDouble(4)));
        }
        System.out.println(list);
    }
}
