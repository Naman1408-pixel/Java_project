import javax.swing.*;
import java.awt.GridLayout;
import java.awt.event.*;
import java.util.List;

public class ExamUI extends JFrame {

    // 🔥 Timer variables
    Timer timer;
    int timeLeft = 60;
    JLabel timerLabel;

    JLabel questionLabel;
    JRadioButton optA, optB, optC, optD;
    JButton nextButton;

    int currentQuestion = 0;
    int score = 0;

    List<Question> questions;

    public ExamUI() {
        setTitle("Exam");
        setSize(500, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // 🔌 Load questions from DB
        questions = QuestionService.getQuestions(1);

        // UI components
        questionLabel = new JLabel();
        optA = new JRadioButton();
        optB = new JRadioButton();
        optC = new JRadioButton();
        optD = new JRadioButton();

        ButtonGroup group = new ButtonGroup();
        group.add(optA);
        group.add(optB);
        group.add(optC);
        group.add(optD);

        nextButton = new JButton("Next");

        // 🔥 Timer label
        timerLabel = new JLabel("Time: 60");

        // Layout
        setLayout(new GridLayout(7, 1));
        add(timerLabel);
        add(questionLabel);
        add(optA);
        add(optB);
        add(optC);
        add(optD);
        add(nextButton);

        loadQuestion();

        // 🔥 Timer logic
        timer = new Timer(1000, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                timeLeft--;
                timerLabel.setText("Time: " + timeLeft);

                if (timeLeft <= 0) {
                    timer.stop();
                    JOptionPane.showMessageDialog(null, "Time Up!");
                    showResult();
                }
            }
        });
        timer.start();

        // Button logic
        nextButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                checkAnswer();
                currentQuestion++;

                if (currentQuestion < questions.size()) {
                    loadQuestion();
                } else {
                    showResult();
                }
            }
        });
    }

    // 🔄 Load question
    void loadQuestion() {
        Question q = questions.get(currentQuestion);

        questionLabel.setText(q.question);
        optA.setText(q.a);
        optB.setText(q.b);
        optC.setText(q.c);
        optD.setText(q.d);
    }

    // ✅ Check answer
    void checkAnswer() {
        Question q = questions.get(currentQuestion);

        if (optA.isSelected() && q.correct.equals("A"))
            score++;
        if (optB.isSelected() && q.correct.equals("B"))
            score++;
        if (optC.isSelected() && q.correct.equals("C"))
            score++;
        if (optD.isSelected() && q.correct.equals("D"))
            score++;
    }

    // 📊 Show result + save to DB
    void showResult() {
        timer.stop();

        // Save result (user_id=1, exam_id=1)
        ResultService.saveResult(1, 1, score);

        new ResultUI(score, questions.size()).setVisible(true);
        dispose();
    }
}