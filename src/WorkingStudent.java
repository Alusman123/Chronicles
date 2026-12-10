import java.util.Random;
import java.util.Scanner;

class WorkingStudent extends Student {
    private final Random eventRandom = new Random();

    public WorkingStudent(String name, String course) {
        super(name, course, 2.75, 4500, 35);
    }

    @Override
    public void studyStrategy() {
        System.out.println(getName() + " studies after work.");
        applyStudyPoints(4);
        changeStress(10);
    }

    @Override
    public void study() {
        studyStrategy();
    }

    @Override
    public void rest() {
        System.out.println(getName() + " takes a short break.");
        changeStress(-15);
    }

    @Override
    public void attendClass() {
        System.out.println(getName() + " attends class while balancing work.");
        applyAttendancePoints(3);
        changeStress(8);
    }

    @Override
    public void work() {
        System.out.println(getName() + " completes a work shift.");
        changeMoney(1000);
        changeStress(15);
    }

    public boolean triggerSpecialEvent(Scanner eventInput) {
        int choice;

        if (getStress() >= 90) {
            choice = respond(
                    eventInput,
                    "BURNOUT! You're completely exhausted.",
                    "Take a leave to recover",
                    "Push through anyway");

            if (choice == 1) {
                changeMoney(-300);
                setStress(60);
                applyStudyPoints(-3);
                applyAttendancePoints(-2);
                System.out.println(getName() + " takes a leave and recovers, but falls behind.");
            } else {
                changeStress(5);
                applyStudyPoints(-5);
                applyAttendancePoints(-3);
                System.out.println(getName() + " pushes through and performance suffers.");
            }
            return true;
        }

        switch (eventRandom.nextInt(8)) {
            case 0:
                choice = respond(
                        eventInput,
                        "You fall asleep in class after a night shift.",
                        "Splash water on your face and keep listening",
                        "Let yourself nap through it");
                if (choice == 1) {
                    applyAttendancePoints(1);
                    changeStress(5);
                    System.out.println(getName() + " fights the sleepiness and catches most of the lesson.");
                } else {
                    applyAttendancePoints(-2);
                    changeStress(-5);
                    System.out.println(getName() + " rests but misses the lesson.");
                }
                break;
            case 1:
                choice = respond(
                        eventInput,
                        "A coworker asks you to cover their shift.",
                        "Cover the shift for extra pay",
                        "Politely decline");
                if (choice == 1) {
                    changeMoney(900);
                    changeStress(15);
                    applyStudyPoints(-2);
                    System.out.println(getName() + " earns extra but has less time to study.");
                } else {
                    changeStress(-2);
                    System.out.println(getName() + " keeps the schedule as planned.");
                }
                break;
            case 2:
                choice = respond(
                        eventInput,
                        "Your classmates invite you to hang out after class.",
                        "Join them for a bit",
                        "Go straight to work",
                        "Go home and rest");
                if (choice == 1) {
                    changeStress(-12);
                    changeMoney(-200);
                    System.out.println(getName() + " enjoys a rare break with friends.");
                } else if (choice == 2) {
                    changeMoney(500);
                    changeStress(8);
                    System.out.println(getName() + " heads to work and earns a little extra.");
                } else {
                    changeStress(-8);
                    System.out.println(getName() + " goes home and recharges.");
                }
                break;
            case 3:
                choice = respond(
                        eventInput,
                        "Your laptop breaks right before a project deadline.",
                        "Pay for an emergency repair",
                        "Borrow a classmate's laptop",
                        "Use the school computer lab");
                if (choice == 1) {
                    changeMoney(-1500);
                    changeStress(5);
                    System.out.println(getName() + " pays for the repair and finishes on time.");
                } else if (choice == 2) {
                    changeStress(8);
                    applyStudyPoints(1);
                    System.out.println(getName() + " finishes the project but feels awkward asking.");
                } else {
                    changeStress(10);
                    applyStudyPoints(-1);
                    System.out.println(getName() + " rushes to the lab and barely makes it.");
                }
                break;
            case 4:
                choice = respond(
                        eventInput,
                        "Your salary is delayed this week.",
                        "Ask your manager when it will be released",
                        "Borrow money from family",
                        "Budget tightly until it arrives");
                if (choice == 1) {
                    changeStress(8);
                    System.out.println(getName() + " gets an answer but still has to wait.");
                } else if (choice == 2) {
                    changeMoney(1000);
                    changeStress(5);
                    System.out.println(getName() + " gets help but feels guilty.");
                } else {
                    changeMoney(-200);
                    changeStress(10);
                    System.out.println(getName() + " skips meals and stretches every peso.");
                }
                break;
            case 5:
                choice = respond(
                        eventInput,
                        "You catch a cold, but you have work and class.",
                        "Rest at home for the day",
                        "Go to work and class anyway");
                if (choice == 1) {
                    changeStress(-10);
                    changeMoney(-300);
                    applyAttendancePoints(-2);
                    System.out.println(getName() + " recovers but loses a day of pay and class.");
                } else {
                    changeStress(15);
                    applyStudyPoints(-2);
                    System.out.println(getName() + " pushes through but can barely focus.");
                }
                break;
            case 6:
                choice = respond(
                        eventInput,
                        "Your manager scolds you for being tired at work.",
                        "Apologize and promise to do better",
                        "Explain that you're also a student");
                if (choice == 1) {
                    changeStress(10);
                    System.out.println(getName() + " swallows the pride and keeps the job safe.");
                } else {
                    changeStress(-3);
                    changeMoney(200);
                    System.out.println(getName() + " gets understanding and a lighter schedule.");
                }
                break;
            default:
                choice = respond(
                        eventInput,
                        "A scholarship for working students is open for applications.",
                        "Spend the night preparing your requirements",
                        "Skip it, you're too busy");
                if (choice == 1) {
                    changeStress(12);
                    applyStudyPoints(-1);
                    if (eventRandom.nextInt(100) < 50) {
                        changeMoney(2500);
                        System.out.println(getName() + " got the scholarship!");
                    } else {
                        System.out.println(getName() + " wasn't selected this time.");
                    }
                } else {
                    changeStress(-2);
                    System.out.println(getName() + " lets the opportunity pass.");
                }
                break;
        }

        return true;
    }

    private int respond(Scanner eventInput, String event, String... options) {
        applyEvent(event);
        for (int i = 0; i < options.length; i++) {
            System.out.println((i + 1) + ". " + options[i]);
        }

        while (true) {
            System.out.print("Your response: ");
            String line = eventInput.nextLine().trim();
            try {
                int choice = Integer.parseInt(line);
                if (choice >= 1 && choice <= options.length) return choice;
            } catch (NumberFormatException e) {
                // Continue prompting until a valid menu option is entered.
            }
            System.out.println("Invalid input. Enter a number from 1 to " + options.length + ".");
        }
    }
}
