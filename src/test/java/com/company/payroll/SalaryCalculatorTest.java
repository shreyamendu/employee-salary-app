
package com.company.payroll;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SalaryCalculatorTest {

    SalaryCalculator calculator = new SalaryCalculator();

    @Test
    void testCalculateSalary() {
        assertEquals(45000,
                calculator.calculateSalary(30000, 10000, 5000));
    }

    @Test
    void testCalculateSalaryWithZeroBonus() {
        assertEquals(40000,
                calculator.calculateSalary(30000, 10000, 0));
    }

    @Test
    void testCalculateSalaryWithZeroHRA() {
        assertEquals(35000,
                calculator.calculateSalary(30000, 0, 5000));
    }

    @Test
    void testCalculateAnnualSalary() {
        assertEquals(540000,
                calculator.calculateAnnualSalary(45000));
    }

    @Test
    void testNegativeSalary() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculateSalary(-30000, 10000, 5000));
    }

    @Test
    void testNegativeMonthlySalary() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculateAnnualSalary(-45000));
    }
}
