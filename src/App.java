import java.util.Random;
import java.util.Scanner;

public class App {
    private static final int EVENTS_PER_SEMESTER = 5;
    private static final Scanner input = new Scanner(System.in);
    private static final Random random = new Random();
    public static void main(String[] args) {
        System.out.println("======================================");
        System.out.println("       !!COLLEGE CHRONICLES SIMULATOR!!");
        System.out.println("======================================");
        System.out.println("1. New Game");
        System.out.println("2. Exit");

        int menu = readInt("Choose: ", 1, 2);
        if (menu == 2) {
            System.out.println("Thank you for playing <3");
            input.close();
            return;
        }

        System.out.print("\nEnter your name: ");
        String name = input.nextLine().trim();
        while (name.isEmpty()) {
            System.out.print("Name cannot be empty. Enter your name: ");
            name = input.nextLine().trim();
        }

        System.out.print("Enter your course (BSIT only, still in development): ");
        String course = input.nextLine().trim();
        while (course.isEmpty()) {
            System.out.print("Course cannot be empty. Enter your course!!!!!!: ");
            course = input.nextLine().trim();
        }

        System.out.println("\nChoose your previous-life background:");
        System.out.println("1. Regular student");
        System.out.println("2. Working student");
        int background = readInt("Choose: ", 1, 2);

        System.out.println("\nCustomize starting settings?");
        System.out.println("1. Yes");
        System.out.println("2. No (Use default settings)");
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

        System.out.println("\nA story of a previous life... almost forgot to mention that you are a student!");
        System.out.println("Your college journey begins. Your choices shape your future. Good luck, " + player.getName() + "!");
        System.out.println("Student profile created. Total student objects: " + Student.getStudentsCreated());

        playGame(player);
        input.close();
    }

    private static void playGame(Student player) {
        for (int year = 1; year <= 4; year++) {
            for (int semester = 1; semester <= 2; semester++) {
                player.setProgress(year, semester);
                player.beginSemester();

                System.out.println("\n--------------------------------------");
                System.out.println("       YEAR " + year + " - SEMESTER " + semester);
                System.out.println("---------------------------------------");

                runSemesterEvents(player);
                player.displayStatus();

                MiniGames.playSemesterMiniGames(player, input, random);
                finishSemester(player);
                player.displayStatus();

                if (player.getStress() >= 90) {
                    System.out.println("\nWarning: Your stress kana sa buhay. Remember to balance your activities.");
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
            System.out.println("\nEvent " + eventNumber + " of " + EVENTS_PER_SEMESTER);
            if (player instanceof WorkingStudent) {
                ((WorkingStudent) player).triggerSpecialEvent(input);
                continue;
            }
            RegularStudent.Event event = RegularStudent.getRandomEvent(random);
            System.out.println("\nCHALLENGE: " + event.getDescription());
            System.out.println(event.getChallenge());

            RegularStudent.Choice[] choices = event.getChoices();
            for (int i = 0; i < choices.length; i++) {
                System.out.println((i + 1) + ". " + choices[i].getDescription());
            }

            int choiceIndex = readInt("Choose: ", 1, choices.length) - 1;
            RegularStudent.Choice choice = choices[choiceIndex];
            clearConsole();
            player.applyEvent(choice.getDescription(), choice.getMoneyChange(),
                    choice.getStressChange(), choice.getAcademicPoints());
        }
    }

    private static void clearConsole() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    private static void finishSemester(Student player) {
        player.showSubjects();
        int failed = player.countFailedSubjects();

        if (failed == 0) {
            System.out.println("\nYou passed all subjects. Status: REGULAR.");
        } else {
            System.out.println("\nYou failed " + failed + " subject(s). Status: IRREGULAR.");
            System.out.println("Bagsak ka sa ibang subjects. Need to retake them next semester.");

            System.out.println("1. Retake failed subjects now?");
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
                    System.out.println("Napasa mo den lahat ng subjects.");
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
        System.out.println("\n--------------------------------------");
        System.out.println("              GRADUATION!");
        System.out.println("---------------------------------------");
        System.out.println("CONGRATSSSSS, " + player.getName() + "!");
        System.out.println("You have completed all eight semesters.");

        if (player.getGpa() <= 1.50) {
            System.out.println("ENDING: ACADEMIC ACHIEVER");
            System.out.println("Paldo isa sa SAMMA CUM LAUDE");
        } else if (player.getStress() >= 80) {
            System.out.println("ENDING: THE SURVIVOR");
            System.out.println("At least hindi sumuko, diba?");
        } else if (player.getMoney() >= 7000) {
            System.out.println("ENDING: FINANCIALLY PREPARED");
            System.out.println("Wow paldo, mayaman ka na sa buhay. Good job!");
        } else {
            System.out.println("ENDING: COLLEGE GRADUATE");
            System.out.println("Meh, decent job, decent life. Congrats!");
        }

        player.displayStatus();
        System.out.println("Total student objects created: " + Student.getStudentsCreated());
        System.out.println("Salamat sa paglaro! Hope you enjoyed the simulation.");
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
