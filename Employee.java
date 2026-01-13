abstract class Employee {

    String name;
    double salary;
    String jobTitle;

    // Constructor
    Employee(String name, double salary, String jobTitle) {
        this.name = name;
        this.salary = salary;
        this.jobTitle = jobTitle;
    }

    // Abstract methods
    abstract double calculateBonus();
    abstract void jobDuty();
}
