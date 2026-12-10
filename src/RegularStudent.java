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
        "May need kang bayaran sa school!",
        "Binigyan ka ng small reward!",
        "Several deadlines make the week busy.",
        "Free week mo ngayon.",
        "Nilalagnat ka at naka miss ka for study.",
        "Tinulungan ka ng mga classmates mo.",
        "You win a campus competition!",
        "Extra work brings in money but takes study time.",
        "Your professor mo binigyan ng class ng extra-credit task.",
        "Nahihirapan kana sa class mo and need to catch up.",
        "A team project ang nakasalalay sa contribution mo."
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
                        "May need kang bayaran sa school.What will you do?",
                        new Choice[]{
                            new Choice("Pay it now and reduce your savings", -300, 10, 0),
                            new Choice("Ask for a promissory note", -150, 5, 0),
                            new Choice("Delay the payment and risk a penalty", -500, 15, -3)
                        });
            case 2:
                return new Event(POSSIBLE_EVENTS[eventIndex],
                        "How will you celebrate the academic reward?",
                        new Choice[]{
                            new Choice("Kunin ang reward and keep studying paden.", 100, -3, 10),
                            new Choice("I guess you deserved a break", 50, -10, 5),
                            new Choice("Donate it to a classmate", -50, -5, 12)
                        });
            case 3:
                return new Event(POSSIBLE_EVENTS[eventIndex],
                        "Several deadlines are approaching. What do you do?",
                        new Choice[]{
                            new Choice("Mag Schedule ka at tapusin sa tamang oras", 0, 12, 8),
                            new Choice("Prioritize the hardest subject", 0, 8, 5),
                            new Choice("Cramming nalang toh", 0, -5, -8)
                        });
            case 4:
                return new Event(POSSIBLE_EVENTS[eventIndex],
                        "Free week mo ngayon. Ano ang gagawin mo?",
                        new Choice[]{
                            new Choice("Homework first ofc", 0, -5, 10),
                            new Choice("Tara laro valo", 0, -15, 2),
                            new Choice("Advance study", 0, -3, 8)
                        });
            case 5:
                return new Event(POSSIBLE_EVENTS[eventIndex],
                        "You are sick. How do you handle missing study time?",
                        new Choice[]{
                            new Choice("Rest and recover completely", 0, -15, -5),
                            new Choice("Study lightly between rests", 0, 0, 2),
                            new Choice("Aral pa lalo?", -100, 20, -8)
                        });
            case 6:
                return new Event(POSSIBLE_EVENTS[eventIndex],
                        "The study group invites you. What is your role?",
                        new Choice[]{
                            new Choice("Maging Leader?", 0, 5, 12),
                            new Choice("Mag contribute ng maayos", 0, -5, 8),
                            new Choice("Walang ambag?", 0, 5, -5)
                        });
            case 7:
                return new Event(POSSIBLE_EVENTS[eventIndex],
                        "You win a competition. How do you respond?",
                        new Choice[]{
                            new Choice("Thank the team and share the prize", 300, -5, 15),
                            new Choice("Keep the prize and celebrate", 500, -8, 12),
                            new Choice("Opportunity para maging malakas pa lalo", 100, 5, 18)
                        });
            case 8:
                return new Event(POSSIBLE_EVENTS[eventIndex],
                        "Nagbigay nanaman ng activity biglaan. Do you accept it?",
                        new Choice[]{
                            new Choice("Accept and resched nanaman", 600, 15, -5),
                            new Choice("Tapusin na agad", 300, 8, 0),
                            new Choice("Decline to protect your studies", 0, -5, 5)
                        });
            case 9:
                return new Event(POSSIBLE_EVENTS[eventIndex],
                        "Binigyan ka ng extra-credit task. What do you do?",
                        new Choice[]{
                            new Choice("Complete it carefully", 0, 8, 12),
                            new Choice("Basta submit lang", 0, 2, 5),
                            new Choice("Bigay na yan", 0, -8, -3)
                        });
            case 10:
                return new Event(POSSIBLE_EVENTS[eventIndex],
                        "A difficult exam exposed a weak area. How do you catch up?",
                        new Choice[]{
                            new Choice("Patulong sa mga kaklase at mag study plan", 0, 8, 12),
                            new Choice("Study extra hours on your own", 0, 15, 8),
                            new Choice("Panalangin nalang toh", 0, 5, -10)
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
