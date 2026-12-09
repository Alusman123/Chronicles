public class Subject {
    private final String name;
    private int grade;

    public Subject(String name) {
        this.name = name;
        this.grade = 70;
    }

    public String getName() { return name; }
    public int getGrade() { return grade; }

    public void addPoints(int points) {
        grade = Math.max(0, Math.min(100, grade + points));
    }

    public void setGrade(int grade) {
        this.grade = Math.max(0, Math.min(100, grade));
    }

    public boolean passed() {
        return grade >= 75;
    }
}
