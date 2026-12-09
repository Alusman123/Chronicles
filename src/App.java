import java.util.Random;
import java.util.Scanner;

public class App {
    private static final int EVENTS_PER_SEMESTER = 5;
    private static final Scanner input = new Scanner(System.in);
    private static final Random random = new Random();
    private static final GameEvent[] EVENTS = {
        new GameEvent("A classmate shares helpful notes!", 0, -5, 5),
        new GameEvent("You need to pay unexpected school expenses.", -400, 8, 0),
        new GameEvent("You receive a small academic reward!", 500, -5, 3),
        new GameEvent("Several deadlines make the week busy.", 0, 12, -3),
        new GameEvent("You have a calm and productive week.", 100, -10, 2),
        new GameEvent("You catch a cold and miss some study time.", -200, 12, -5),
        new GameEvent("A study group helps you understand the lessons.", -50, -3, 8),
        new GameEvent("You win a campus competition!", 300, -2, 5),
        new GameEvent("Extra work brings in money but takes study time.", 600, 10, -2),
        new GameEvent("Your professor gives the class an extra-credit task.", 0, 3, 10)
    };

    public static void main(String[] args) {
        System.out.println("======================================");
        System.out.println("       STUDENT LIFE SIMULATION");
        System.out.println("======================================");
        System.out.println("1. New Game");
        System.out.println("2. Exit");

        int menu = readInt("Choose: ", 1, 2);
        if (menu == 2) {
            System.out.println("Thank you for playing!");
            input.close();
            return;
        }

        System.out.print("\nEnter your name: ");
        String name = input.nextLine().trim();
        while (name.isEmpty()) {
            System.out.print("Name cannot be empty. Enter your name: ");
            name = input.nextLine().trim();
        }

        System.out.print("Enter your course: ");
        String course = input.nextLine().trim();
        while (course.isEmpty()) {
            System.out.print("Course cannot be empty. Enter your course: ");
            course = input.nextLine().trim();
        }

        System.out.println("\nChoose your previous-life background:");
        System.out.println("1. Regular student");
        System.out.println("2. Working student");
        int background = readInt("Choose: ", 1, 2);

        System.out.println("\nCustomize starting settings?");
        System.out.println("1. Yes");
        System.out.println("2. Use default settings");
        int customize = readInt("Choose: ", 1, 2);

        Student player;
        if (background == 1) {
            if (customize == 1) {
                double gpa = readDouble("Starting GPA (1.00-5.00): ", 1.00, 5.00);
                int money = readInt("Starting money (0-10000): ", 0, 10000);
                int stress = readInt("Starting stress (0-100): ", 0, 100);
                player = new RegularStudent(name, course, gpa, money, stress);
            } else {
                player = new RegularStudent(name, course);
            }
        } else {
            player = new WorkingStudent(name, course);
            if (customize == 1) {
                player.setMoney(readInt("Starting money (0-10000): ", 0, 10000));
                player.setStress(readInt("Starting stress (0-100): ", 0, 100));
            }
        }

        System.out.println("\nA story of a previous life...");
        System.out.println("Your college journey begins. Your choices shape your future.");
        System.out.println("Student profile created. Total student objects: " + Student.getStudentsCreated());

        playGame(player);
        input.close();
    }

    private static void playGame(Student player) {
        for (int year = 1; year <= 4; year++) {
            for (int semester = 1; semester <= 2; semester++) {
                player.setProgress(year, semester);
                player.beginSemester();

                System.out.println("\n======================================");
                System.out.println("       YEAR " + year + " - SEMESTER " + semester);
                System.out.println("======================================");

                runSemesterEvents(player);
                player.displayStatus();

                // Three decisions per semester
                for (int actionNumber = 1; actionNumber <= 3; actionNumber++) {
                    System.out.println("\nChoose an action (" + actionNumber + "/3):");
                    System.out.println("1. Study");
                    System.out.println("2. Rest");
                    System.out.println("3. Attend class");
                    System.out.println("4. Part-time job");
                    int action = readInt("Choose: ", 1, 4);

                    switch (action) {
                        case 1: player.study(); break;
                        case 2: player.rest(); break;
                        case 3: player.attendClass(); break;
                        case 4: player.work(); break;
                    }
                }

                finishSemester(player);
                player.displayStatus();

                if (player.getStress() >= 90) {
                    System.out.println("\nWarning: Your stress is very high. Remember to balance your activities.");
                }

                if (semester == 2 && year < 4) {
                    System.out.println("\nYou are advancing to Year " + (year + 1) + ".");
                }
            }
        }
        showGraduationEnding(player);
    }

    private static void runSemesterEvents(Student player) {
        System.out.println("\n--- SEMESTER EVENTS ---");
        for (int eventNumber = 1; eventNumber <= EVENTS_PER_SEMESTER; eventNumber++) {
            GameEvent event = EVENTS[random.nextInt(EVENTS.length)];
            System.out.println("\nEvent " + eventNumber + " of " + EVENTS_PER_SEMESTER);
            player.applyEvent(event.description, event.moneyChange,
                    event.stressChange, event.academicPoints);
        }
    }

    private static class GameEvent {
        private final String description;
        private final int moneyChange;
        private final int stressChange;
        private final int academicPoints;

        private GameEvent(String description, int moneyChange, int stressChange,
                          int academicPoints) {
            this.description = description;
            this.moneyChange = moneyChange;
            this.stressChange = stressChange;
            this.academicPoints = academicPoints;
        }
    }

    private static void finishSemester(Student player) {
        player.showSubjects();
        int failed = player.countFailedSubjects();

        if (failed == 0) {
            System.out.println("\nYou passed all subjects. Status: REGULAR.");
        } else {
            System.out.println("\nYou failed " + failed + " subject(s). Status: IRREGULAR.");
            System.out.println("You may retake the failed subjects.");

            System.out.println("1. Retake failed subjects now");
            System.out.println("2. Continue and retake later");
            int choice = readInt("Choose: ", 1, 2);

            if (choice == 1) {
                for (Subject subject : player.getSubjects()) {
                    if (!subject.passed()) {
                        subject.addPoints(10);
                        System.out.println("Retake completed: " + subject.getName()
                                + " - new grade: " + subject.getGrade());
                    }
                }
                failed = player.countFailedSubjects();
                if (failed == 0) {
                    System.out.println("All retaken subjects are now passed.");
                } else {
                    System.out.println("Some subjects still need to be retaken.");
                }
            }
        }

        player.calculateGpa();
        System.out.printf("Updated semester GPA: %.2f%n", player.getGpa());
        System.out.println("Academic progress updated.");
    }

    private static void showGraduationEnding(Student player) {
        System.out.println("\n======================================");
        System.out.println("              GRADUATION!");
        System.out.println("======================================");
        System.out.println("Congratulations, " + player.getName() + "!");
        System.out.println("You have completed all eight semesters.");

        if (player.getGpa() <= 1.50) {
            System.out.println("ENDING: ACADEMIC ACHIEVER");
            System.out.println("You finished with excellent academic performance!");
        } else if (player.getStress() >= 80) {
            System.out.println("ENDING: THE SURVIVOR");
            System.out.println("You completed college while facing many challenges.");
        } else if (player.getMoney() >= 7000) {
            System.out.println("ENDING: FINANCIALLY PREPARED");
            System.out.println("You graduated while managing your finances.");
        } else {
            System.out.println("ENDING: COLLEGE GRADUATE");
            System.out.println("Your effort and decisions brought you to graduation.");
        }

        player.displayStatus();
        System.out.println("Total student objects created: " + Student.getStudentsCreated());
        System.out.println("Thank you for playing!");
    }

    private static int readInt(String message, int min, int max) {
        while (true) {
            System.out.print(message);
            if (input.hasNextInt()) {
                int value = input.nextInt();
                input.nextLine();
                if (value >= min && value <= max) return value;
            } else {
                input.nextLine();
            }
            System.out.println("Invalid input. Enter a number from " + min + " to " + max + ".");
        }
    }

    private static double readDouble(String message, double min, double max) {
        while (true) {
            System.out.print(message);
            if (input.hasNextDouble()) {
                double value = input.nextDouble();
                input.nextLine();
                if (value >= min && value <= max) return value;
            } else {
                input.nextLine();
            }
            System.out.println("Invalid input. Enter a value from " + min + " to " + max + ".");
        }
    }
}
