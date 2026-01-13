class Manager extends Employee {

    Manager(String name, double salary) {
        super(name, salary, "Manager");
    }

    @Override
    double calculateBonus() {
        return salary * 0.20;
    }

    @Override
    void jobDuty() {
        System.out.println(name + " manages people");
    }
}
