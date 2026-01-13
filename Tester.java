class Tester extends Employee {

    Tester(String name, double salary) {
        super(name, salary, "Tester");
    }

    @Override
    double calculateBonus() {
        return salary * 0.05;
    }

    @Override
    void jobDuty() {
        System.out.println(name + " tests applications");
    }
}
