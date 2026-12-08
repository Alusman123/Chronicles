public class WorkingStudent extends Student {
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
}
