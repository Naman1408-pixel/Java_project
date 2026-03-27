import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    public static void main(String[] args) {
        try {
            String url = "jdbc:mysql://localhost:3306/online_exam";
            String user = "root";
            String password = "root123"; // your password

            Connection conn = DriverManager.getConnection(url, user, password);

            System.out.println("Connected to database!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}