import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import javax.swing.JOptionPane;

public class CreateDb {
    public static void main(String[] args) {
        try {
            // 1. Load MySQL JDBC Driver (optional in recent Java versions)
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2. Get database connection
            String url = "jdbc:mysql://localhost:3306/"; // MySQL server URL
            String user = "root"; // your MySQL username
            String password = "Mounesh@96"; // your MySQL password

            Connection conn = DriverManager.getConnection(url, user, password);

            // 3. Get database name from user
            String dbName = JOptionPane.showInputDialog("Enter Database Name to Create:");

            // 4. Create SQL statement
            Statement stmt = conn.createStatement();
            String sql = "CREATE DATABASE " + dbName;

            // 5. Execute statement
            stmt.executeUpdate(sql);

            // 6. Show success message
            JOptionPane.showMessageDialog(null, "Database '" + dbName + "' created successfully!");

            // 7. Close connection
            stmt.close();
            conn.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
