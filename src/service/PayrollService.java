package service;

public class PayrollService {

    // 10% Bonus
    public static double calculateBonus(double salary) {
        return salary * 0.10;
    }

    // 5% Tax
    public static double calculateTax(double salary) {
        return salary * 0.05;
    }

    // Final Salary
    public static double calculateTotalSalary(
            double salary,
            double bonus,
            double tax) {

        return salary + bonus - tax;
    }
}