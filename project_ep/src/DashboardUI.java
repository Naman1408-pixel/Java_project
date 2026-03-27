import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class DashboardUI extends JFrame {

    JButton startExamButton;

    public DashboardUI() {
        setTitle("Dashboard");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        startExamButton = new JButton("Start Exam");

        setLayout(new FlowLayout());
        add(startExamButton);

        startExamButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new ExamUI().setVisible(true);
                dispose();
            }
        });
    }
}