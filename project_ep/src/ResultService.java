import java.sql.*;

public class ResultService {

    public static void saveResult(int userId, int examId, int score) {
        try {
            String url = "jdbc:mysql://localhost:3306/online_exam";
            String user = "root";
            String password = "root123";

            Connection conn = DriverManager.getConnection(url, user, password);

            String query = "INSERT INTO results (user_id, exam_id, score) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(query);

            ps.setInt(1, userId);
            ps.setInt(2, examId);
            ps.setInt(3, score);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}