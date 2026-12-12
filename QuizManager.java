package quizapplication;

public class QuizManager {
    private Question[] questions;
    private int currentQuestion;
    private int score;

    public QuizManager() {
        questions = new Question[] {
            new Question("What is your name ?",
                new String[] {"rimon", "rh", "inherit", "super"}, 0),
            new Question("Which keyword is used to inherit a class in Java?",
                new String[] {"implements", "extends", "inherit", "super"}, 1),

            new Question("Which method is the starting point of a Java application?",
                new String[] {"start()", "run()", "main()", "init()"}, 2),

            new Question("Which concept hides data inside a class?",
                new String[] {"Inheritance", "Encapsulation", "Polymorphism", "Abstraction"}, 1),

            new Question("Which keyword creates an object in Java?",
                new String[] {"class", "this", "new", "static"}, 2),

            new Question("Which data type stores true or false?",
                new String[] {"int", "String", "char", "boolean"}, 3),

            new Question("Which access modifier gives access only inside the same class?",
                new String[] {"public", "private", "protected", "default"}, 1),

            new Question("Which symbol ends most Java statements?",
                new String[] {".", ":", ";", ","}, 2),

            new Question("Which loop checks its condition before each iteration?",
                new String[] {"while", "do-while", "switch", "try-catch"}, 0),

            new Question("Which keyword is used to create a child class relationship?",
                new String[] {"extends", "package", "return", "final"}, 0),

            new Question("Which collection-like structure stores multiple values of the same type?",
                new String[] {"method", "array", "constructor", "interface"}, 1)
        };

        currentQuestion = 0;
        score = 0;
    }

    public Question getCurrentQuestion() {
        return questions[currentQuestion];
    }

    public int getCurrentQuestionNumber() {
        return currentQuestion + 1;
    }

    public int getTotalQuestions() {
        return questions.length;
    }

    public void submitAnswer(int selectedAnswerIndex) {
        if (questions[currentQuestion].isCorrect(selectedAnswerIndex)) {
            score++;
        }
        currentQuestion++;
    }

    public boolean hasMoreQuestions() {
        return currentQuestion < questions.length;
    }

    public int getScore() {
        return score;
    }

    public void restart() {
        currentQuestion = 0;
        score = 0;
    }
}
