import java.util.Random;

public class RegularStudent extends Student {
    public static final class Choice {
        private final String description;
        private final int moneyChange;
        private final int stressChange;
        private final int academicPoints;

        public Choice(String description, int moneyChange,
                      int stressChange, int academicPoints) {
            this.description = description;
            this.moneyChange = moneyChange;
            this.stressChange = stressChange;
            this.academicPoints = academicPoints;
        }

        public String getDescription() { return description; }
        public int getMoneyChange() { return moneyChange; }
        public int getStressChange() { return stressChange; }
        public int getAcademicPoints() { return academicPoints; }
    }

    public static final class Event {
        private final String description;
        private final String challenge;
        private final Choice[] choices;

        public Event(String description, String challenge, Choice[] choices) {
            this.description = description;
            this.challenge = challenge;
            this.choices = choices;
        }

        public String getDescription() { return description; }
        public String getChallenge() { return challenge; }
        public Choice[] getChoices() { return choices; }
    }

    private static final String[] POSSIBLE_EVENTS = {
        "A classmate shares helpful notes!",
        "You need to pay unexpected school expenses.",
        "You receive a small academic reward!",
        "Several deadlines make the week busy.",
        "You have a calm and productive week.",
        "You catch a cold and miss some study time.",
        "A study group helps you understand the lessons.",
        "You win a campus competition!",
        "Extra work brings in money but takes study time.",
        "Your professor gives the class an extra-credit task.",
        "You struggle with a difficult exam and need to catch up.",
        "A team project depends on you completing your part."
    };

    public static Event getRandomEvent(Random random) {
        int eventIndex = random.nextInt(POSSIBLE_EVENTS.length);

        switch (eventIndex) {
            case 0:
                return new Event(POSSIBLE_EVENTS[eventIndex],
                        "How will you use the helpful notes?",
                        new Choice[]{
                            new Choice("Share and review them with a study group", 0, 5, 10),
                            new Choice("Keep them and study alone", 0, 0, 8),
                            new Choice("Ignore them and relax", 0, -10, -2)
                        });
            case 1:
                return new Event(POSSIBLE_EVENTS[eventIndex],
                        "How will you cover the unexpected expense?",
                        new Choice[]{
                            new Choice("Pay it now and reduce your savings", -300, 10, 0),
                            new Choice("Ask for a school payment arrangement", -150, 5, 0),
                            new Choice("Delay the payment and risk a penalty", -500, 15, -3)
                        });
            case 2:
                return new Event(POSSIBLE_EVENTS[eventIndex],
                        "How will you celebrate the academic reward?",
                        new Choice[]{
                            new Choice("Save the reward and continue studying", 100, -3, 10),
                            new Choice("Spend a little on a deserved break", 50, -10, 5),
                            new Choice("Donate it to a classmate", -50, -5, 12)
                        });
            case 3:
                return new Event(POSSIBLE_EVENTS[eventIndex],
                        "Several deadlines are approaching. What do you do?",
                        new Choice[]{
                            new Choice("Create a schedule and finish all tasks", 0, 12, 8),
                            new Choice("Prioritize the hardest subject", 0, 8, 5),
                            new Choice("Submit work late and rest", 0, -5, -8)
                        });
            case 4:
                return new Event(POSSIBLE_EVENTS[eventIndex],
                        "You have a calm week. How do you use it?",
                        new Choice[]{
                            new Choice("Get ahead on assignments", 0, -5, 10),
                            new Choice("Rest and recharge", 0, -15, 2),
                            new Choice("Spend time helping classmates", 0, -3, 8)
                        });
            case 5:
                return new Event(POSSIBLE_EVENTS[eventIndex],
                        "You are sick. How do you handle missing study time?",
                        new Choice[]{
                            new Choice("Rest and recover completely", 0, -15, -5),
                            new Choice("Study lightly between rests", 0, 0, 2),
                            new Choice("Push through despite feeling ill", -100, 20, -8)
                        });
            case 6:
                return new Event(POSSIBLE_EVENTS[eventIndex],
                        "The study group invites you. What is your role?",
                        new Choice[]{
                            new Choice("Lead the discussion", 0, 5, 12),
                            new Choice("Join quietly and focus", 0, -5, 8),
                            new Choice("Skip it and waste the opportunity", 0, 5, -5)
                        });
            case 7:
                return new Event(POSSIBLE_EVENTS[eventIndex],
                        "You win a competition. How do you respond?",
                        new Choice[]{
                            new Choice("Thank the team and share the prize", 300, -5, 15),
                            new Choice("Keep the prize and celebrate", 500, -8, 12),
                            new Choice("Use the opportunity to train harder", 100, 5, 18)
                        });
            case 8:
                return new Event(POSSIBLE_EVENTS[eventIndex],
                        "Extra work is offered. Do you accept it?",
                        new Choice[]{
                            new Choice("Accept and manage a tighter schedule", 600, 15, -5),
                            new Choice("Accept only a few hours", 300, 8, 0),
                            new Choice("Decline to protect your studies", 0, -5, 5)
                        });
            case 9:
                return new Event(POSSIBLE_EVENTS[eventIndex],
                        "You are given an extra-credit task. What do you do?",
                        new Choice[]{
                            new Choice("Complete it carefully", 0, 8, 12),
                            new Choice("Submit only the minimum effort", 0, 2, 5),
                            new Choice("Ignore it and use the time to rest", 0, -8, -3)
                        });
            case 10:
                return new Event(POSSIBLE_EVENTS[eventIndex],
                        "A difficult exam exposed a weak area. How do you catch up?",
                        new Choice[]{
                            new Choice("Ask for help and create a study plan", 0, 8, 12),
                            new Choice("Study extra hours on your own", 0, 15, 8),
                            new Choice("Hope to pass without changing anything", 0, 5, -10)
                        });
            default:
                return new Event(POSSIBLE_EVENTS[eventIndex],
                        "Your team project depends on your contribution. What do you do?",
                        new Choice[]{
                            new Choice("Finish your part early and help others", -100, 10, 12),
                            new Choice("Complete only your assigned section", 0, 5, 6),
                            new Choice("Leave it for the others to finish", 0, 15, -10)
                        });
        }
    }

    public RegularStudent(String name, String course) {
        super(name, course);
    }

    public RegularStudent(String name, String course,
                          double gpa, int money, int stress) {
        super(name, course, gpa, money, stress);
    }

    @Override
    public void studyStrategy() {
        System.out.println(getName() + " follows a regular study schedule.");
        applyStudyPoints(5);
        changeStress(8);
    }

    @Override
    public void study() {
        studyStrategy();
    }

    @Override
    public void rest() {
        System.out.println(getName() + " takes time to rest.");
        changeStress(-20);
    }

    @Override
    public void attendClass() {
        System.out.println(getName() + " attends class.");
        applyAttendancePoints(3);
        changeStress(5);
    }

    @Override
    public void work() {
        System.out.println(getName() + " works a part-time job.");
        changeMoney(700);
        changeStress(12);
    }
}
