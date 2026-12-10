import java.util.ArrayList;
import java.util.List;

public abstract class Student implements StudentActions {
    private static int studentsCreated = 0;

    private final String name;
    private final String course;
    private double gpa;
    private int money;
    private int stress;
    private int year = 1;
    private int semester = 1;
    private int totalFailedSubjects;
    private int studyPoints;
    private int attendancePoints;
    private final List<Subject> subjects = new ArrayList<>();

    public Student(String name, String course) {
        this(name, course, 2.50, 3000, 20);
    }

    // Constructor overloading
    public Student(String name, String course, double gpa, int money, int stress) {
        this.name = name;
        this.course = course;
        this.gpa = gpa;
        this.money = Math.max(0, money);
        this.stress = Math.max(0, Math.min(100, stress));
        studentsCreated++;
    }

    public static int getStudentsCreated() { return studentsCreated; }

    public String getName() { return name; }
    public String getCourse() { return course; }
    public double getGpa() { return gpa; }
    public int getMoney() { return money; }
    public int getStress() { return stress; }
    public int getYear() { return year; }
    public int getSemester() { return semester; }
    public int getTotalFailedSubjects() { return totalFailedSubjects; }
    public List<Subject> getSubjects() { return subjects; }

    public void setMoney(int amount) { money = Math.max(0, amount); }
    public void setStress(int amount) { stress = Math.max(0, Math.min(100, amount)); }
    public void changeMoney(int amount) { setMoney(money + amount); }
    public void changeStress(int amount) { setStress(stress + amount); }

    public void setProgress(int year, int semester) {
        this.year = year;
        this.semester = semester;
    }

    public void beginSemester() {
        subjects.clear();
        subjects.add(new Subject("Object-Oriented Programming"));
        subjects.add(new Subject("Data Structures"));
        subjects.add(new Subject("Platform Technologies"));
        subjects.add(new Subject("Mathematics"));
        subjects.add(new Subject("General Education"));
        studyPoints = 0;
        attendancePoints = 0;
    }

    public void applyStudyPoints(int points) {
        studyPoints += points;
        for (Subject subject : subjects) subject.addPoints(points);
    }

    public void applyAttendancePoints(int points) {
        attendancePoints += points;
        for (Subject subject : subjects) subject.addPoints(points);
    }

    // Method overloading
    public void applyEvent(String event) {
        System.out.println("\nEVENT: " + event);
    }

    public void applyEvent(String event, int moneyChange, int stressChange) {
        applyEvent(event, moneyChange, stressChange, 0);
    }

    public void applyEvent(String event, int moneyChange, int stressChange, int academicPoints) {
        applyEvent(event);
        if (moneyChange != 0) {
            System.out.println("  " + (moneyChange > 0 ? "BUFF" : "NERF")
                    + " - Money: " + signedAmount(moneyChange));
        }
        if (stressChange != 0) {
            System.out.println("  " + (stressChange < 0 ? "BUFF" : "NERF")
                    + " - Stress: " + signedAmount(stressChange));
        }
        if (academicPoints != 0) {
            System.out.println("  " + (academicPoints > 0 ? "BUFF" : "NERF")
                    + " - Grades: " + signedAmount(academicPoints) + " points");
        }
        changeMoney(moneyChange);
        changeStress(stressChange);
        for (Subject subject : subjects) {
            subject.addPoints(academicPoints);
        }
    }

    private String signedAmount(int amount) {
        return amount > 0 ? "+" + amount : Integer.toString(amount);
    }

    public void calculateGpa() {
        int total = 0;
        for (Subject subject : subjects) total += subject.getGrade();
        double average = total / (double) subjects.size();

        if (average >= 95) gpa = 1.00;
        else if (average >= 90) gpa = 1.25;
        else if (average >= 85) gpa = 1.50;
        else if (average >= 80) gpa = 1.75;
        else if (average >= 75) gpa = 2.00;
        else if (average >= 70) gpa = 2.50;
        else gpa = 5.00;
    }

    public int countFailedSubjects() {
        int failed = 0;
        for (Subject subject : subjects) {
            if (!subject.passed()) failed++;
        }
        return failed;
    }

    public void showSubjects() {
        System.out.println("\n~~~~~SEMESTER GRADES~~~~~");
        for (Subject subject : subjects) {
            System.out.printf("%-30s %3d  %s%n",
                    subject.getName(), subject.getGrade(),
                    subject.passed() ? "PASSED" : "FAILED");
        }
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~");
    }

    public void displayStatus() {
        System.out.println("\n~~~~~STUDENT STATUS~~~~~");
        System.out.println("Name: " + name);
        System.out.println("Course: " + course);
        System.out.println("Year " + year + " | Semester " + semester);
        System.out.printf("GPA: %.2f%n", gpa);
        System.out.println("Money: P" + money);
        System.out.println("Stress: " + stress + "/100");
        System.out.println("Bagsak ka need mo bumawi this sem.: " + countFailedSubjects());
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~");
    }

    public abstract void studyStrategy();
}
