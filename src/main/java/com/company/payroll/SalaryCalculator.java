
package com.company.payroll;

public class SalaryCalculator {

    public double calculateSalary(double basic, double hra, double bonus) {

        if (basic < 0 || hra < 0 || bonus < 0) {
            throw new IllegalArgumentException(
                    "Salary components cannot be negative");
        }

        return basic + hra + bonus;
    }

    public double calculateAnnualSalary(double monthlySalary) {

        if (monthlySalary < 0) {
            throw new IllegalArgumentException(
                    "Monthly salary cannot be negative");
        }

        return monthlySalary * 12;
    }
}
