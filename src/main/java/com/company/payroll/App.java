package com.company.payroll;
 
public class App {
 
    public static void main(String[] args) {
 
        SalaryCalculator calculator =
                new SalaryCalculator();
 
        double netSalary =
                calculator.calculateNetSalary(
                        50000, 10000, 5000);
 
        System.out.println(
                "Employee Net Salary: " + netSalary);
    }
}
 
 
