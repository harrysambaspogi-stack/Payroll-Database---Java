package db_payroll;
import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    // The 'connect' function acts as the bridge. It returns a Connection object
    // that other parts of your app use to send commands to MySQL.
    public static Connection connect() {
        try {
            // 1. Load the Driver: This tells Java how to speak the MySQL language.
            // NOTE: Check your spelling here! Usually it is "com.mysql.cj.jdbc.Driver"
            Class.forName("com.mysql.cj.jdbc.Driver"); 
            
            // 2. The Connection String:
            // "jdbc:MySQL" = The protocol used.
            // "localhost:3307" = The address of your filing cabinet.
            // "payroll" = The specific database name.
            // "root", "" = Your keys (Username and Password).
            return DriverManager.getConnection("jdbc:MySQL://localhost:3306/payroll", "root", "");
            
        } catch (Exception e) {
            // If anything goes wrong (XAMPP is off, or the DB name is wrong), 
            // we catch the error here so the app doesn't just crash.
            System.out.println("Database Connection error: " + e.getMessage());
            return null;
        }
    }
}