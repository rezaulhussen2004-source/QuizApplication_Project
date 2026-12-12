package quizapplication;

import javax.swing.*;
import java.awt.*;

public class Main extends JFrame {
    private QuizManager quiz;
    private JLabel questionNumberLabel;
    private JLabel questionLabel;
    private JRadioButton[] optionButtons;
    private ButtonGroup optionGroup;
    private JButton nextButton;
    private JPanel mainPanel;
    private CardLayout cardLayout;

    public Main() {
        quiz = new QuizManager();

        setTitle("Java Quiz Application");
        setSize(650, 430);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        mainPanel.add(createWelcomePanel(), "welcome");
        mainPanel.add(createQuizPanel(), "quiz");
        mainPanel.add(createResultPanel(), "result");

        add(mainPanel);
        cardLayout.show(mainPanel, "welcome");
    }

    private JPanel createWelcomePanel() {
        JPanel panel = new JPanel(new GridLayout(4, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(45, 70, 45, 70));
        panel.setBackground(new Color(235, 243, 252));

        JLabel title = new JLabel("JAVA KNOWLEDGE QUIZ", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 26));

        JLabel info = new JLabel("Answer 10 multiple-choice questions", SwingConstants.CENTER);
        info.setFont(new Font("Arial", Font.PLAIN, 16));

        JButton startButton = new JButton("Start Quiz");
        styleButton(startButton);
        startButton.addActionListener(e -> {
            quiz.restart();
            showQuestion();
            cardLayout.show(mainPanel, "quiz");
        });

        JLabel note = new JLabel("Each correct answer gives 1 mark.", SwingConstants.CENTER);

        panel.add(title);
        panel.add(info);
        panel.add(startButton);
        panel.add(note);

        return panel;
    }

    private JPanel createQuizPanel() {
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(25, 35, 25, 35));

        questionNumberLabel = new JLabel("Question 1/10");
        questionNumberLabel.setFont(new Font("Arial", Font.BOLD, 16));

        questionLabel = new JLabel("Question text");
        questionLabel.setFont(new Font("Arial", Font.BOLD, 19));

        JPanel topPanel = new JPanel(new GridLayout(2, 1, 5, 15));
        topPanel.add(questionNumberLabel);
        topPanel.add(questionLabel);

        JPanel optionsPanel = new JPanel(new GridLayout(4, 1, 8, 8));
        optionButtons = new JRadioButton[4];
        optionGroup = new ButtonGroup();

        for (int i = 0; i < optionButtons.length; i++) {
            optionButtons[i] = new JRadioButton();
            optionButtons[i].setFont(new Font("Arial", Font.PLAIN, 16));
            optionGroup.add(optionButtons[i]);
            optionsPanel.add(optionButtons[i]);
        }

        nextButton = new JButton("Next");
        styleButton(nextButton);
        nextButton.addActionListener(e -> goToNextQuestion());

        panel.add(topPanel, BorderLayout.NORTH);
        panel.add(optionsPanel, BorderLayout.CENTER);
        panel.add(nextButton, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createResultPanel() {
        JPanel panel = new JPanel(new GridLayout(3, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(55, 70, 55, 70));

        JLabel title = new JLabel("Quiz Completed!", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 26));

        JLabel scoreLabel = new JLabel("", SwingConstants.CENTER);
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 22));

        JButton restartButton = new JButton("Restart Quiz");
        styleButton(restartButton);
        restartButton.addActionListener(e -> {
            quiz.restart();
            showQuestion();
            cardLayout.show(mainPanel, "quiz");
        });

        panel.add(title);
        panel.add(scoreLabel);
        panel.add(restartButton);

        // Store the score label so it can be updated after the quiz.
        panel.putClientProperty("scoreLabel", scoreLabel);

        return panel;
    }

    private void showQuestion() {
        Question question = quiz.getCurrentQuestion();

        questionNumberLabel.setText("Question " + quiz.getCurrentQuestionNumber()
                + " / " + quiz.getTotalQuestions());
        questionLabel.setText("<html>" + question.getQuestionText() + "</html>");

        String[] options = question.getOptions();
        for (int i = 0; i < optionButtons.length; i++) {
            optionButtons[i].setText(options[i]);
            optionButtons[i].setSelected(false);
        }

        optionGroup.clearSelection();

        if (quiz.getCurrentQuestionNumber() == quiz.getTotalQuestions()) {
            nextButton.setText("Finish");
        } else {
            nextButton.setText("Next");
        }
    }

    private void goToNextQuestion() {
        int selectedIndex = -1;

        for (int i = 0; i < optionButtons.length; i++) {
            if (optionButtons[i].isSelected()) {
                selectedIndex = i;
                break;
            }
        }

        if (selectedIndex == -1) {
            JOptionPane.showMessageDialog(this, "Please select an answer first.");
            return;
        }

        quiz.submitAnswer(selectedIndex);

        if (quiz.hasMoreQuestions()) {
            showQuestion();
        } else {
            showResult();
        }
    }

    private void showResult() {
        JPanel resultPanel = (JPanel) mainPanel.getComponent(2);
        JLabel scoreLabel = (JLabel) resultPanel.getClientProperty("scoreLabel");
        scoreLabel.setText("Your score: " + quiz.getScore()
                + " / " + quiz.getTotalQuestions());
        cardLayout.show(mainPanel, "result");
    }

    private void styleButton(JButton button) {
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setBackground(new Color(45, 105, 175));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Main().setVisible(true);
        });
    }
}
