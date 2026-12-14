package com.company.payroll;
 
public class SalaryCalculator {
 
    public double calculateNetSalary(
            double basicSalary,
            double bonus,
            double deduction) {
 
        if (basicSalary < 0) {
            throw new IllegalArgumentException(
                "Basic salary cannot be negative");
        }
 
        if (bonus < 0 || deduction < 0) {
            throw new IllegalArgumentException(
                "Bonus and deduction cannot be negative");
        }
 
        double netSalary =
                basicSalary + bonus - deduction;
 
        return netSalary;
    }
 
    public double calculateAnnualSalary(
            double monthlySalary) {
 
        if (monthlySalary < 0) {
            throw new IllegalArgumentException(
                "Monthly salary cannot be negative");
        }
 
        return monthlySalary * 12;
    }
}
 
