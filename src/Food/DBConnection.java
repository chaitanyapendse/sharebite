package Food;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class DBConnection {
    

private static final String URL = "jdbc:mysql://127.0.0.1:3306/food_share_login"; 
private static final String USER = "root";  
private static final String PASSWORD = "CPen_196866!!";
    

    // This method returns a valid database connection
    public static Connection getConnection() {
        Connection conn = null;
        try {
            // 1. Load the JDBC Driver (com.mysql.cj.jdbc.Driver)
            // Note: This step is technically optional in modern Java, but good practice.
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // 2. Establish the connection
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            
        } catch (ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(null, "MySQL Driver not found! Ensure the Connector/J JAR is in the Libraries folder.", "Database Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Database connection failed! Is XAMPP MySQL running on port 3307?", "Connection Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
        return conn;
    }
    
    // Optional: Simple test method (not strictly required for the project)
    public static void main(String[] args) {
        Connection testConn = getConnection();
        if (testConn != null) {
            JOptionPane.showMessageDialog(null, "Connection Successful!", "Test Result", JOptionPane.INFORMATION_MESSAGE);
            try {
                testConn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}