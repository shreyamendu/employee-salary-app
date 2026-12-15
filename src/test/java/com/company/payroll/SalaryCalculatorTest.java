package com.company.payroll;
 
import org.junit.jupiter.api.Test;
 
import static org.junit.jupiter.api.Assertions.*;
 
public class SalaryCalculatorTest {
 
    SalaryCalculator calculator =
            new SalaryCalculator();
 
    @Test
    void testNetSalaryCalculation() {
 
        double result =
                calculator.calculateNetSalary(
                        50000, 10000, 5000);
 
        assertEquals(55000, result);
    }
 
    @Test
    void testAnnualSalaryCalculation() {
 
        double result =
                calculator.calculateAnnualSalary(50000);
 
        assertEquals(600000, result);
    }
 
    @Test
    void testZeroBonus() {
 
        double result =
                calculator.calculateNetSalary(
                        50000, 0, 5000);
 
        assertEquals(45000, result);
    }
 
    @Test
    void testNegativeBasicSalary() {
 
        assertThrows(
                IllegalArgumentException.class,
                () -> calculator.calculateNetSalary(
                        -50000, 10000, 5000)
        );
    }
 
    @Test
    void testNegativeBonus() {
 
        assertThrows(
                IllegalArgumentException.class,
                () -> calculator.calculateNetSalary(
                        50000, -1000, 5000)
        );
    }
 
    @Test
    void testNegativeDeduction() {
 
        assertThrows(
                IllegalArgumentException.class,
                () -> calculator.calculateNetSalary(
                        50000, 10000, -500)
        );
    }
}
 
