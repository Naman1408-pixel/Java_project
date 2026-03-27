import java.sql.*;

public class LoginService {

    public static boolean login(String email, String password) {
        try {
            String url = "jdbc:mysql://localhost:3306/online_exam";
            String user = "root";
            String dbPassword = "root123"; // your MySQL password

            Connection conn = DriverManager.getConnection(url, user, dbPassword);

            String query = "SELECT * FROM users WHERE email=? AND password=?";
            PreparedStatement ps = conn.prepareStatement(query);

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}