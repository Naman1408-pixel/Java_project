import javax.swing.*;
import java.awt.*;

public class ResultUI extends JFrame {

    public ResultUI(int score, int total) {
        setTitle("Result");
        setSize(300, 200);
        setLocationRelativeTo(null);

        int percentage = (score * 100) / total;

        JLabel resultLabel = new JLabel("Score: " + score + "/" + total);
        JLabel percentLabel = new JLabel("Percentage: " + percentage + "%");

        setLayout(new GridLayout(2, 1));
        add(resultLabel);
        add(percentLabel);
    }
}