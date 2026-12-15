
package com.company.payroll;

public class App {

    public static void main(String[] args) {

        SalaryCalculator calculator = new SalaryCalculator();

        double basicSalary = 30000;
        double hra = 10000;
        double bonus = 5000;

        double totalSalary = calculator.calculateSalary(
                basicSalary, hra, bonus);

        System.out.println("Employee Salary Details");
        System.out.println("-----------------------");
        System.out.println("Basic Salary: " + basicSalary);
        System.out.println("HRA: " + hra);
        System.out.println("Bonus: " + bonus);
        System.out.println("Total Salary: " + totalSalary);
    }
}
