package com.day2p1.model;
import com.day2p1.interfaces.Taxable;
public class FullTimeEmployee extends Employee implements Taxable {
    private double salary;
    public FullTimeEmployee(String name, double salary) {
        super(name);
        this.salary = salary;
    }
    @Override
    public double calculateSalary() {
        return salary;
    }
    @Override
    public double calculateTax() {
        return salary * 0.1; // Assuming a flat tax rate of 20%
    }
}
