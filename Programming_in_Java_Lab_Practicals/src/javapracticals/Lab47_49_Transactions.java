package javapracticals;

// Lab 47-49 : Transactions
import java.sql.*;
import java.util.*;
public class Lab47_49_Transactions {
    static Connection connect()throws SQLException {
        return DriverManager.getConnection("jdbc:mysql://localhost:3306/dsoops",System.getenv().getOrDefault("DB_USER","root"),System.getenv().getOrDefault("DB_PASSWORD",""));
    }
    public static void main(String[] args)throws SQLException {
        try(Connection c=connect()) {
            c.setAutoCommit(false);
            try(PreparedStatement a=c.prepareStatement("UPDATE Account SET balance=balance-? WHERE id=? AND balance>=?");PreparedStatement b=c.prepareStatement("UPDATE Account SET balance=balance+? WHERE id=?")) {
                a.setDouble(1,100);
                a.setInt(2,1);
                a.setDouble(3,100);
                b.setDouble(1,100);
                b.setInt(2,2);
                if(a.executeUpdate()!=1||b.executeUpdate()!=1)throw new SQLException("Transfer failed","45000");
                c.commit();
                System.out.println("Committed");
            }
            catch(SQLException e) {
                c.rollback();
                System.out.println("Rolled back: "+e.getSQLState()+" "+e.getErrorCode()+" "+e.getMessage());
            }
            finally {
                c.setAutoCommit(true);
            }
        }
    }
}
