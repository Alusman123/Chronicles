import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

class MiniGames {
    private static final int ROUNDS = 3;
    private static final int PERFECT_STRESS_BONUS = -4;
    private static final int PERFECT_MONEY_BONUS = 100;
    private static final int ALL_PERFECT_MONEY_BONUS = 300;

    private static final class Question {
        final String text;
        final int answer;
        final String[] options;

        Question(String text, int answer, String... options) {
            this.text = text;
            this.answer = answer;
            this.options = options;
        }
    }

    private static final class Result {
        final String subject;
        final String game;
        final int score;
        final int gradeChange;

        Result(String subject, String game, int score, int gradeChange) {
            this.subject = subject;
            this.game = game;
            this.score = score;
            this.gradeChange = gradeChange;
        }
    }

    private static final Question[] OOP_QUESTIONS = {
        new Question("Which OOP principle hides internal data behind methods?",
                2, "Inheritance", "Encapsulation", "Polymorphism"),
        new Question("Which keyword lets a class inherit from another class in Java?",
                1, "extends", "implements", "inherits"),
        new Question("What do we call a method with the same name but different parameters?",
                3, "Overriding", "Overwriting", "Overloading"),
        new Question("Which keyword prevents a class from being instantiated when used on a class?",
                2, "static", "abstract", "final"),
        new Question("Which is true about an interface in Java?",
                1, "It declares methods a class must implement",
                "It can be instantiated directly",
                "It cannot be implemented by a class")
    };

    private static final Question[] DS_QUESTIONS = {
        new Question("A stack follows which order?", 2, "FIFO", "LIFO", "Random"),
        new Question("A queue follows which order?", 1, "FIFO", "LIFO", "Sorted"),
        new Question("You push 1, 2, 3 onto a stack, then pop once. What is on top?",
                3, "1", "3", "2"),
        new Question("Which structure gives O(1) average lookup by key?",
                2, "Linked list", "Hash table", "Array scan"),
        new Question("Binary search requires the data to be...",
                1, "Sorted", "Unique", "In a linked list")
    };

    private static final Question[] PLATFORM_QUESTIONS = {
        new Question("TRUE or FALSE: The JVM runs Java bytecode.", 1, "True", "False"),
        new Question("TRUE or FALSE: A compiler translates source code before it runs.", 1, "True", "False"),
        new Question("TRUE or FALSE: RAM keeps its data when the power is turned off.", 2, "True", "False"),
        new Question("TRUE or FALSE: An operating system manages hardware resources.", 1, "True", "False"),
        new Question("TRUE or FALSE: HTTP is used for sending email between servers.", 2, "True", "False"),
        new Question("TRUE or FALSE: A GPU is designed for many parallel calculations.", 1, "True", "False")
    };

    public static void playSemesterMiniGames(Student player, Scanner in, Random random) {
        System.out.println("\n======================================");
        System.out.println("        SUBJECT MINI-GAMES");
        System.out.println("======================================");
        System.out.println("Play one mini-game per subject to boost your grades!");
        System.out.println("3 correct: +8 | 2 correct: +4 | 1 correct: -2 | 0 correct: -5");

        List<Result> results = new ArrayList<>();
        results.add(playQuiz("Object-Oriented Programming", "OOP Quiz", OOP_QUESTIONS, in, random));
        results.add(playQuiz("Data Structures", "Stack & Queue Quiz", DS_QUESTIONS, in, random));
        results.add(playQuiz("Platform Technologies", "True or False Rush", PLATFORM_QUESTIONS, in, random));
        results.add(playMathGame("Mathematics", "Quick Math", in, random));
        results.add(playGuessGame("General Education", "Number Hunt", in, random));

        applyResults(player, results);
        showSummary(results);
    }

    private static Result playQuiz(String subject, String game, Question[] pool,
                                   Scanner in, Random random) {
        System.out.println("\n--- " + subject.toUpperCase() + ": " + game + " ---");
        int[] order = pickDistinct(pool.length, ROUNDS, random);
        int score = 0;

        for (int round = 0; round < ROUNDS; round++) {
            Question question = pool[order[round]];
            System.out.println("\nQuestion " + (round + 1) + " of " + ROUNDS + ": " + question.text);
            for (int i = 0; i < question.options.length; i++) {
                System.out.println((i + 1) + ". " + question.options[i]);
            }

            int pick = readInt(in, "Your answer: ", 1, question.options.length);
            if (pick == question.answer) {
                System.out.println("Correct!");
                score++;
            } else {
                System.out.println("Wrong. The answer was: " + question.options[question.answer - 1]);
            }
        }

        return finish(subject, game, score);
    }

    private static Result playMathGame(String subject, String game, Scanner in, Random random) {
        System.out.println("\n--- " + subject.toUpperCase() + ": " + game + " ---");
        int score = 0;

        for (int round = 1; round <= ROUNDS; round++) {
            int a = random.nextInt(12) + 2;
            int b = random.nextInt(12) + 2;
            int c = random.nextInt(9) + 1;
            int answer;
            String problem;

            switch (random.nextInt(3)) {
                case 0:
                    problem = a + " x " + b;
                    answer = a * b;
                    break;
                case 1:
                    problem = a + " + " + b + " x " + c;
                    answer = a + b * c;
                    break;
                default:
                    problem = "(" + a + " + " + b + ") x " + c;
                    answer = (a + b) * c;
                    break;
            }

            System.out.println("\nProblem " + round + " of " + ROUNDS + ": What is " + problem + "?");
            int guess = readInt(in, "Your answer: ", Integer.MIN_VALUE, Integer.MAX_VALUE);
            if (guess == answer) {
                System.out.println("Correct!");
                score++;
            } else {
                System.out.println("Wrong. The answer was: " + answer);
            }
        }

        return finish(subject, game, score);
    }

    private static Result playGuessGame(String subject, String game, Scanner in, Random random) {
        System.out.println("\n--- " + subject.toUpperCase() + ": " + game + " ---");
        System.out.println("I'm thinking of a number from 1 to 20. You have 5 tries.");
        int secret = random.nextInt(20) + 1;
        int score = 0;

        for (int attempt = 1; attempt <= 5; attempt++) {
            int guess = readInt(in, "Guess " + attempt + " of 5: ", 1, 20);
            if (guess == secret) {
                System.out.println("You found it!");
                if (attempt <= 3) {
                    score = 3;
                } else if (attempt == 4) {
                    score = 2;
                } else {
                    score = 1;
                }
                break;
            }
            System.out.println(guess < secret ? "Too low." : "Too high.");
        }

        if (score == 0) {
            System.out.println("Out of tries. The number was " + secret + ".");
        }
        return finish(subject, game, score);
    }

    private static Result finish(String subject, String game, int score) {
        int change;
        switch (score) {
            case 3:
                change = 8;
                break;
            case 2:
                change = 4;
                break;
            case 1:
                change = -2;
                break;
            default:
                change = -5;
                break;
        }
        System.out.println("Score: " + score + "/" + ROUNDS);
        return new Result(subject, game, score, change);
    }

    private static void applyResults(Student player, List<Result> results) {
        int perfectCount = 0;
        int totalMoney = 0;
        int totalStress = 0;

        for (Result result : results) {
            for (Subject subject : player.getSubjects()) {
                if (subject.getName().equals(result.subject)) {
                    subject.addPoints(result.gradeChange);
                }
            }
            if (result.score == ROUNDS) {
                perfectCount++;
                totalMoney += PERFECT_MONEY_BONUS;
                totalStress += PERFECT_STRESS_BONUS;
            }
        }

        if (perfectCount == results.size()) {
            totalMoney += ALL_PERFECT_MONEY_BONUS;
        }

        if (totalMoney != 0 || totalStress != 0) {
            System.out.println("\nMINI-GAME BONUS!");
            if (totalMoney != 0) System.out.println("  BUFF - Money: +" + totalMoney);
            if (totalStress != 0) System.out.println("  BUFF - Stress: " + totalStress);
            if (perfectCount == results.size()) {
                System.out.println("  Flawless run! Every subject mini-game was perfect.");
            }
            player.changeMoney(totalMoney);
            player.changeStress(totalStress);
        }
    }

    private static void showSummary(List<Result> results) {
        System.out.println("\n~~~~~MINI-GAME RESULTS~~~~~");
        for (Result result : results) {
            String verdict;
            if (result.score == ROUNDS) verdict = "ACED";
            else if (result.score >= 2) verdict = "GOOD";
            else verdict = "STRUGGLED";

            String change = result.gradeChange > 0
                    ? "+" + result.gradeChange
                    : Integer.toString(result.gradeChange);
            System.out.printf("%-30s %d/%d  %-9s Grade %s%n",
                    result.subject, result.score, ROUNDS, verdict, change);
        }
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~");
    }

    private static int readInt(Scanner in, String message, int min, int max) {
        while (true) {
            System.out.print(message);
            String line = in.nextLine().trim();
            try {
                int value = Integer.parseInt(line);
                if (value >= min && value <= max) return value;
            } catch (NumberFormatException e) {
                // Continue to the validation message below.
            }
            System.out.println("Invalid input. Enter a valid number.");
        }
    }

    private static int[] pickDistinct(int poolSize, int count, Random random) {
        List<Integer> indexes = new ArrayList<>();
        for (int i = 0; i < poolSize; i++) indexes.add(i);
        Collections.shuffle(indexes, random);

        int[] picked = new int[count];
        for (int i = 0; i < count; i++) picked[i] = indexes.get(i);
        return picked;
    }
}
