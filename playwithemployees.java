public class playwithemployees {

    public static void main(String[] args) {

        Employee e1 = new Manager("Alice", 100000);
        Employee e2 = new Developer("Bob", 80000);
        Employee e3 = new Tester("Charlie", 60000);

        Employee[] employees = { e1, e2, e3 };

        double totalBonus = calculateTotalBonus(employees);

        for (Employee e : employees) {
            e.jobDuty();
            System.out.println("Bonus: " + e.calculateBonus());
            System.out.println();
        }

        System.out.println("Total bonus handed out: " + totalBonus);
    }

    // Method to calculate total bonus
    static double calculateTotalBonus(Employee[] employees) {
        double total = 0;

        for (Employee e : employees) {
            total += e.calculateBonus();
        }

        return total;
    }
}
