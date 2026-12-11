package javapracticals;

// Lab 37-39 : JDBCCrud
import java.sql.*;
import java.util.*;
public class Lab37_39_JDBCCrud {
    static Connection connect()throws SQLException {
        return DriverManager.getConnection("jdbc:mysql://localhost:3306/dsoops",System.getenv().getOrDefault("DB_USER","root"),System.getenv().getOrDefault("DB_PASSWORD",""));
    }
    public static void main(String[] args)throws SQLException {
        Scanner sc=new Scanner(System.in);
        try(Connection c=connect()) {
            while(true) {
                System.out.println("1 Add 2 Display All 3 Search by ID 4 Update 5 Delete 6 Exit");
                int x=sc.nextInt();
                if(x==6)break;
                String sql;
                switch(x) {
                    case 1:sql="INSERT INTO Student(name,course,marks) VALUES (?,?,?)";
                    break;
                    case 2:sql="SELECT * FROM Student";
                    break;
                    case 3:sql="SELECT * FROM Student WHERE id=?";
                    break;
                    case 4:sql="UPDATE Student SET marks=? WHERE id=?";
                    break;
                    case 5:sql="DELETE FROM Student WHERE id=?";
                    break;
                    default:continue;
                }
                try(PreparedStatement p=c.prepareStatement(sql)) {
                    if(x==1) {
                        System.out.println("Name course marks");
                        p.setString(1,sc.next());
                        p.setString(2,sc.next());
                        p.setDouble(3,sc.nextDouble());
                    }
                    if(x==3||x==5)p.setInt(1,sc.nextInt());
                    if(x==4) {
                        System.out.println("New marks and ID");
                        p.setDouble(1,sc.nextDouble());
                        p.setInt(2,sc.nextInt());
                    }
                    if(x==2||x==3) {
                        try(ResultSet r=p.executeQuery()) {
                            while(r.next())System.out.println(r.getInt(1)+" "+r.getString(2)+" "+r.getString(3)+" "+r.getDouble(4));
                        }
                    }
                    else System.out.println("Affected: "+p.executeUpdate());
                }
            }
        }
    }
}
