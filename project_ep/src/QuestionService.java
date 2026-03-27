import java.sql.*;
import java.util.*;

public class QuestionService {

    public static List<Question> getQuestions(int examId) {
        List<Question> list = new ArrayList<>();

        try {
            String url = "jdbc:mysql://localhost:3306/online_exam";
            String user = "root";
            String password = "root123";

            Connection conn = DriverManager.getConnection(url, user, password);

            String query = "SELECT * FROM questions WHERE exam_id=?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, examId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new Question(
                        rs.getInt("question_id"),
                        rs.getString("question_text"),
                        rs.getString("option_a"),
                        rs.getString("option_b"),
                        rs.getString("option_c"),
                        rs.getString("option_d"),
                        rs.getString("correct_option")));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}