class Developer extends Employee {

    Developer(String name, double salary) {
        super(name, salary, "Developer");
    }

    @Override
    double calculateBonus() {
        return salary * 0.10;
    }

    @Override
    void jobDuty() {
        System.out.println(name + " builds applications");
    }
}
