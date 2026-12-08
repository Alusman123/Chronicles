public class RegularStudent extends Student {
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
