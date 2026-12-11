package javapracticals;

// Lab 43-46 : Metadata
import java.sql.*;
import java.util.*;
public class Lab43_46_Metadata {
    static Connection connect()throws SQLException {
        return DriverManager.getConnection("jdbc:mysql://localhost:3306/dsoops",System.getenv().getOrDefault("DB_USER","root"),System.getenv().getOrDefault("DB_PASSWORD",""));
    }
    public static void main(String[] args)throws SQLException {
        try(Connection c=connect();Statement s=c.createStatement();ResultSet r=s.executeQuery("SELECT * FROM Student")) {
            ResultSetMetaData m=r.getMetaData();
            System.out.println("Columns: "+m.getColumnCount());
            for(int i=1;i<=m.getColumnCount();i++)System.out.println(m.getColumnName(i)+" "+m.getColumnTypeName(i)+" "+m.getTableName(i));
            DatabaseMetaData d=c.getMetaData();
            System.out.println(d.getDatabaseProductName()+" "+d.getDatabaseProductVersion()+" "+d.getDriverName()+" "+d.getDriverVersion());
        }
    }
}
