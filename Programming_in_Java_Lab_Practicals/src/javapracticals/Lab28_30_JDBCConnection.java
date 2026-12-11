package javapracticals;

// Lab 28-30 : JDBCConnection
import java.sql.*;
import java.util.*;
public class Lab28_30_JDBCConnection {
    static Connection connect()throws SQLException {
        return DriverManager.getConnection("jdbc:mysql://localhost:3306/dsoops",System.getenv().getOrDefault("DB_USER","root"),System.getenv().getOrDefault("DB_PASSWORD",""));
    }
    public static void main(String[] args)throws SQLException {
        try(Connection c=connect();Statement s=c.createStatement()) {
            s.executeUpdate("INSERT INTO Student(name,course,marks) VALUES ('Aman','CSE',85)");
            try(ResultSet r=s.executeQuery("SELECT * FROM Student")) {
                while(r.next())System.out.println(r.getInt("id")+" "+r.getString("name")+" "+r.getString("course")+" "+r.getDouble("marks"));
            }
        }
    }
}
