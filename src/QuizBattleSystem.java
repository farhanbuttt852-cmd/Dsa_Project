import java.util.*;

public class QuizBattleSystem {

    // Question Class
    static class Question {
        String question;
        String[] options;
        char correctAnswer;
        String category;
        String difficulty;

        Question(String question, String[] options,
                 char correctAnswer,
                 String category,
                 String difficulty) {

            this.question = question;
            this.options = options;
            this.correctAnswer = Character.toUpperCase(correctAnswer);
            this.category = category;
            this.difficulty = difficulty;
        }

        boolean checkAnswer(char answer) {
            return Character.toUpperCase(answer) == correctAnswer;
        }
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        ArrayList<Question> questionBank = new ArrayList<>();

        // ================= QUESTIONS =================

        questionBank.add(new Question(
                "What is the capital of Pakistan?",
                new String[]{"A) Lahore", "B) Karachi", "C) Islamabad", "D) Peshawar"},
                'C',
                "General Knowledge",
                "Easy"));

        questionBank.add(new Question(
                "Which data structure follows FIFO?",
                new String[]{"A) Stack", "B) Queue", "C) Tree", "D) Array"},
                'B',
                "DSA",
                "Easy"));

        questionBank.add(new Question(
                "What is the worst-case complexity of Quick Sort?",
                new String[]{"A) O(n)", "B) O(log n)", "C) O(n^2)", "D) O(n log n)"},
                'C',
                "DSA",
                "Hard"));

        questionBank.add(new Question(
                "Which company developed Java?",
                new String[]{"A) Microsoft", "B) Apple", "C) Sun Microsystems", "D) IBM"},
                'C',
                "Programming",
                "Medium"));

        questionBank.add(new Question(
                "Which keyword is used to inherit a class in Java?",
                new String[]{"A) this", "B) super", "C) extends", "D) import"},
                'C',
                "Programming",
                "Easy"));

        questionBank.add(new Question(
                "Which traversal uses Queue?",
                new String[]{"A) DFS", "B) BFS", "C) Inorder", "D) Preorder"},
                'B',
                "DSA",
                "Medium"));

        // ================= CATEGORY SELECTION =================

        System.out.println("\n========== CATEGORY SELECTION ==========");
        System.out.println("1. DSA");
        System.out.println("2. Programming");
        System.out.println("3. General Knowledge");

        int categoryChoice = input.nextInt();
        input.nextLine();

        String selectedCategory;

        switch (categoryChoice) {
            case 1:
                selectedCategory = "DSA";
                break;
            case 2:
                selectedCategory = "Programming";
                break;
            case 3:
                selectedCategory = "General Knowledge";
                break;
            default:
                selectedCategory = "DSA";
        }

        // ================= DIFFICULTY SELECTION =================

        System.out.println("\n========== DIFFICULTY SELECTION ==========");
        System.out.println("1. Easy");
        System.out.println("2. Medium");
        System.out.println("3. Hard");

        int difficultyChoice = input.nextInt();
        input.nextLine();

        String selectedDifficulty;

        switch (difficultyChoice) {
            case 1:
                selectedDifficulty = "Easy";
                break;
            case 2:
                selectedDifficulty = "Medium";
                break;
            case 3:
                selectedDifficulty = "Hard";
                break;
            default:
                selectedDifficulty = "Easy";
        }

        // ================= FILTER QUESTIONS =================

        ArrayList<Question> filteredQuestions = new ArrayList<>();

        for (Question q : questionBank) {
            if (q.category.equalsIgnoreCase(selectedCategory)
                    && q.difficulty.equalsIgnoreCase(selectedDifficulty)) {
                filteredQuestions.add(q);
            }
        }

        if (filteredQuestions.isEmpty()) {
            System.out.println("\nNo questions found for selected category/difficulty!");
            return;
        }

        // ================= SHUFFLE & QUEUE =================

        Collections.shuffle(filteredQuestions);

        Queue<Question> quizQueue = new LinkedList<>();

        int totalQuestions = Math.min(5, filteredQuestions.size());

        for (int i = 0; i < totalQuestions; i++) {
            quizQueue.offer(filteredQuestions.get(i));
        }

        // ================= GAME START =================

        System.out.println("\n================================");
        System.out.println("   MULTIPLAYER QUIZ BATTLE");
        System.out.println("================================");

        System.out.print("Enter Player 1 Name: ");
        String player1 = input.nextLine();

        System.out.print("Enter Player 2 Name: ");
        String player2 = input.nextLine();

        HashMap<String, Integer> scores = new HashMap<>();
        scores.put(player1, 0);
        scores.put(player2, 0);

        int questionNumber = 1;

        while (!quizQueue.isEmpty()) {

            Question q = quizQueue.poll();

            System.out.println("\n--------------------------------");
            System.out.println("Q" + questionNumber + ": " + q.question);
            System.out.println("Category: " + q.category + " | Difficulty: " + q.difficulty);

            for (String option : q.options) {
                System.out.println(option);
            }

            // Score per difficulty
            int points;
            if (q.difficulty.equalsIgnoreCase("Easy"))
                points = 10;
            else if (q.difficulty.equalsIgnoreCase("Medium"))
                points = 20;
            else
                points = 30;

            // Player 1
            System.out.print(player1 + " Answer: ");
            char ans1 = input.next().charAt(0);

            if (q.checkAnswer(ans1)) {
                System.out.println("Correct!");
                scores.put(player1, scores.get(player1) + points);
            } else {
                System.out.println("Wrong!");
            }

            // Player 2
            System.out.print(player2 + " Answer: ");
            char ans2 = input.next().charAt(0);

            if (q.checkAnswer(ans2)) {
                System.out.println("Correct!");
                scores.put(player2, scores.get(player2) + points);
            } else {
                System.out.println("Wrong!");
            }

            questionNumber++;
        }

        // ================= FINAL SCORES =================

        System.out.println("\n================================");
        System.out.println("          FINAL SCORES");
        System.out.println("================================");

        System.out.println(player1 + ": " + scores.get(player1));
        System.out.println(player2 + ": " + scores.get(player2));

        // ================= WINNER =================

        System.out.println("\n========== WINNER ==========");

        if (scores.get(player1) > scores.get(player2)) {
            System.out.println(player1 + " Wins!");
        } else if (scores.get(player2) > scores.get(player1)) {
            System.out.println(player2 + " Wins!");
        } else {
            System.out.println("Match Draw!");
        }

        // ================= LEADERBOARD =================

        System.out.println("\n========== LEADERBOARD ==========");

        ArrayList<Map.Entry<String, Integer>> leaderboard =
                new ArrayList<>(scores.entrySet());

        leaderboard.sort((a, b) -> b.getValue() - a.getValue());

        int rank = 1;

        for (Map.Entry<String, Integer> entry : leaderboard) {
            System.out.println(rank + ". " + entry.getKey()
                    + " - " + entry.getValue() + " points");
            rank++;
        }

        input.close();
    }
}