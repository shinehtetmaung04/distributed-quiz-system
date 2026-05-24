import javax.swing.*;
import java.awt.*;
import java.rmi.Naming;

public class QuizClientGUI {

    private QuizInterface quiz;
    private String username;

    private JFrame frame;
    private JLabel questionLabel;
    private JRadioButton[] options;
    private ButtonGroup group;
    private JButton submitButton;
    private JLabel scoreLabel;
    private JLabel timerLabel;

    private Timer countdownTimer;
    private int timeLeft = 10;

    public QuizClientGUI() {
        try {
            quiz = (QuizInterface) Naming.lookup("rmi://10.181.247.186:2090/QuizService");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Server Connection Failed!");
            System.exit(0);
        }

    while (true) {

    username = JOptionPane.showInputDialog("Enter your name (Max 15 characters):");

 
    if (username == null) {
        JOptionPane.showMessageDialog(null, "Username is required!");
        continue;
    }

    username = username.trim();

   
    if (username.isEmpty()) {
        JOptionPane.showMessageDialog(null, "Username cannot be empty!");
        continue;
    }

   
    if (username.length() > 15) {
        JOptionPane.showMessageDialog(null, "Username too long! Max 15 characters.");
        continue;
    }

    
    if (!username.matches(".*[a-zA-Z].*")) {
        JOptionPane.showMessageDialog(null,
                "Username must contain at least one letter!");
        continue;
    }
    
    int nonLetterCount = 0;
    for (char c : username.toCharArray()) {
        if (!Character.isLetter(c)) {
            nonLetterCount++;
        }
    }

    if (nonLetterCount > 5) {
        JOptionPane.showMessageDialog(null,
                "Maximum 5 numbers/special characters allowed!");
        continue;
    }

    try {
        quiz.registerClient(username);
        break; 
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
    }
}

        createGUI();
        loadQuestion();
    }

    private void createGUI() {
    frame = new JFrame("RMI MCQ Quiz System");
    frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
    frame.setLayout(new BorderLayout(10, 10));

    JPanel top = new JPanel(new BorderLayout());
    top.setBorder(BorderFactory.createEmptyBorder(15, 15, 10, 15));

    questionLabel = new JLabel("", JLabel.CENTER);
    questionLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));

    timerLabel = new JLabel("Time Left: 15s", JLabel.RIGHT);
    timerLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
    timerLabel.setForeground(Color.RED);

    top.add(questionLabel, BorderLayout.CENTER);
    top.add(timerLabel, BorderLayout.EAST);
    frame.add(top, BorderLayout.NORTH);

    JPanel center = new JPanel(new GridLayout(4, 1, 8, 8));
    center.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));

    options = new JRadioButton[4];
    group = new ButtonGroup();

    for (int i = 0; i < 4; i++) {
        options[i] = new JRadioButton();
        options[i].setFont(new Font("Segoe UI", Font.PLAIN, 15));
        group.add(options[i]);
        center.add(options[i]);
    }

    frame.add(center, BorderLayout.CENTER);

    submitButton = new JButton("Submit");
    submitButton.setFont(new Font("Segoe UI", Font.BOLD, 14));

    scoreLabel = new JLabel("Score: 0", JLabel.CENTER);
    scoreLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));

    JPanel bottom = new JPanel(new BorderLayout());
    bottom.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
    bottom.add(scoreLabel, BorderLayout.NORTH);
    bottom.add(submitButton, BorderLayout.SOUTH);

    frame.add(bottom, BorderLayout.SOUTH);

   submitButton.addActionListener(e -> submitAnswer());

frame.pack();

// ⭐ Set a good minimum window size
frame.setMinimumSize(new Dimension(600, 450));

// Center AFTER size is finalized
frame.setLocationRelativeTo(null);

frame.setVisible(true);
}

    private void loadQuestion() {
        try {
            group.clearSelection();

            questionLabel.setText(quiz.getQuestion(username));
            String[] opts = quiz.getOptions(username);

            for (int i = 0; i < 4; i++) {
                options[i].setText(opts[i]);
            }

            int score = quiz.getScore(username);
            int total = quiz.getTotalQuestions();
            scoreLabel.setText("Score: " + score + " / " + total);
            startTimer();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void startTimer() {
        if (countdownTimer != null)
            countdownTimer.stop();

        timeLeft = 15;
        timerLabel.setText("Time Left: 15s");

        countdownTimer = new Timer(1000, e -> {
            timeLeft--;
            timerLabel.setText("Time Left: " + timeLeft + "s");

            if (timeLeft <= 0) {
                countdownTimer.stop();
                autoSubmit();
            }
        });
        countdownTimer.start();
    }

    private void autoSubmit() {
        try {
            quiz.submitAnswer(username, 0); // dummy value
            if (!quiz.hasMoreQuestions(username))
                finishQuiz();
            else
                loadQuestion();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, e.getMessage());
        }
    }

    private void submitAnswer() {
        try {
            int selected = -1;
            for (int i = 0; i < 4; i++)
                if (options[i].isSelected()) selected = i;

            if (selected == -1) {
                JOptionPane.showMessageDialog(frame, "Please select an answer!");
                return;
            }

            countdownTimer.stop();
            quiz.submitAnswer(username, selected);

            if (!quiz.hasMoreQuestions(username))
                finishQuiz();
            else
                loadQuestion();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, e.getMessage());
        }
    }

    private void finishQuiz() {
        submitButton.setEnabled(false);
        questionLabel.setText("Quiz Finished!");
        timerLabel.setText("Time Left: 0s");

        try {
            int finalScore = quiz.getScore(username);
            int total = quiz.getTotalQuestions();
            scoreLabel.setText("Final Score: " + finalScore + " / " + total);

            String review = quiz.getWrongQuestions(username);
            JOptionPane.showMessageDialog(
                    frame,
                    review.isEmpty() ? "All answers correct!" : review,
                    "Quiz Review",
                    JOptionPane.INFORMATION_MESSAGE
                
            );
        } catch (Exception e) {
            e.printStackTrace();
        }
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public static void main(String[] args) {
        new QuizClientGUI();
    }
}