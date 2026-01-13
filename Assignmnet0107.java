public class Assignmnet0107{
    public static void main(String[] args)
    {
        String name= "EUREKA";
        double a= 15.00;
        double b= 16.50;
        System.out.println("HERE IS  THE ANSWER :-");
        System.out.println(concatStringAndSum("EUREKA = ", 15.00, 16.50));
    }
    // method that joins string and sum of two doubles
    private static String concatStringAndSum(String name, double a, double b) {
        double c = a + b;
        return name + c;
    }
}