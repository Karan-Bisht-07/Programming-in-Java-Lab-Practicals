package javapracticals;

// Lab 34-36 : PreparedStatement
import java.sql.*;
import java.util.*;
public class Lab34_36_PreparedStatement {
    static Connection connect()throws SQLException {
        return DriverManager.getConnection("jdbc:mysql://localhost:3306/dsoops",System.getenv().getOrDefault("DB_USER","root"),System.getenv().getOrDefault("DB_PASSWORD",""));
    }
    public static void main(String[] args)throws SQLException {
        System.out.println("PreparedStatement binds values separately from SQL, unlike string concatenation.");
        try(Connection c=connect();PreparedStatement p=c.prepareStatement("INSERT INTO Student(name,course,marks) VALUES (?,?,?)",Statement.RETURN_GENERATED_KEYS)) {
            p.setString(1,"Riya");
            p.setString(2,"CSE");
            p.setDouble(3,90);
            p.executeUpdate();
            int id;
            try(ResultSet k=p.getGeneratedKeys()) {
                k.next();
                id=k.getInt(1);
            }
            try(PreparedStatement u=c.prepareStatement("UPDATE Student SET marks=? WHERE id=?")) {
                u.setDouble(1,95);
                u.setInt(2,id);
                u.executeUpdate();
            }
            try(PreparedStatement q=c.prepareStatement("SELECT * FROM Student WHERE id=?")) {
                q.setInt(1,id);
                try(ResultSet r=q.executeQuery()) {
                    while(r.next())System.out.println(r.getString("name")+" "+r.getDouble("marks"));
                }
            }
        }
    }
}
