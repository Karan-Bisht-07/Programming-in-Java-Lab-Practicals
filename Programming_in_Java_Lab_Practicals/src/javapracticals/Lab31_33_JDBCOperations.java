package javapracticals;

// Lab 31-33 : JDBCOperations
import java.sql.*;
import java.util.*;
public class Lab31_33_JDBCOperations {
    static Connection connect()throws SQLException {
        return DriverManager.getConnection("jdbc:mysql://localhost:3306/dsoops",System.getenv().getOrDefault("DB_USER","root"),System.getenv().getOrDefault("DB_PASSWORD",""));
    }
    public static void main(String[] args)throws SQLException {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter name course marks");
        String n=in.next().replace("'","''"),course=in.next().replace("'","''");
        double m=in.nextDouble();
        try(Connection c=connect();Statement s=c.createStatement()) {
            System.out.println(s.executeUpdate("INSERT INTO Student(name,course,marks) VALUES ('"+n+"','"+course+"',"+m+")"));
            System.out.println("Enter ID and new marks");
            int id=in.nextInt();
            System.out.println(s.executeUpdate("UPDATE Student SET marks="+in.nextDouble()+" WHERE id="+id));
            System.out.println("Enter ID to delete");
            System.out.println(s.executeUpdate("DELETE FROM Student WHERE id="+in.nextInt()));
            try(ResultSet r=s.executeQuery("SELECT * FROM Student")) {
                while(r.next())System.out.println(r.getInt(1)+" "+r.getString(2)+" "+r.getString(3)+" "+r.getDouble(4));
            }
        }
    }
}
